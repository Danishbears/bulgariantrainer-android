package com.danishbears.bulgariantrainer.aorist

import com.danishbears.bulgariantrainer.data.*
import java.time.Clock
import java.util.UUID
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.*

enum class AoristContextKind { NEW, UNCHANGED, CONFLICT, INVALID }
data class AoristContextRow(
    val id: String,
    val verbId: String,
    val person: String,
    val template: String,
    val kind: AoristContextKind,
    val issue: String? = null,
)
data class AoristContextSummary(val datasetId:String,val added:Int,val unchanged:Int,val total:Int)
data class AoristContextPreview internal constructor(val id:String,val filename:String,val rows:List<AoristContextRow>,val error:String?,
    internal val bytes:ByteArray,internal val fingerprint:String,internal val expires:Long,internal val epoch:Long) {
    val canConfirm: Boolean
        get() = error == null && rows.isNotEmpty() &&
            rows.all { it.kind == AoristContextKind.NEW || it.kind == AoristContextKind.UNCHANGED }
}

class AoristContextRepository internal constructor(private val db:TrainerDatabase,private val clock:Clock=Clock.systemUTC()) {
    private val dao=db.aoristContextDao();private val verbs=db.aoristDao();private val content=AoristRepository(db,clock)
    private suspend fun dataset(doc:JsonObject):AoristDatasetEntity {
        val id=AoristContextContent.text(doc,"verbDatasetId");val revision=AoristContextContent.revision(doc,"verbDatasetRevision")
        val d=verbs.dataset(id)?:throw AoristException("$.verbDatasetId: сначала импортируйте глаголы $id, ревизия $revision.")
        if(d.revision!=revision)throw AoristException("$.verbDatasetRevision: нужна ревизия $revision набора $id, сейчас ${d.revision}.")
        return d
    }
    private suspend fun resolve(d:AoristDatasetEntity,e:JsonObject):AoristRecord {
        val id=AoristContextContent.text(e,"verbId")
        val v=verbs.identity(d.id,id)?:throw AoristException("${AoristContextContent.text(e,"id")}.verbId: глагол $id отсутствует в ${d.externalId}.")
        val record=content.get(v.id)
        if(AoristContent.answers(record.entry,AoristContextContent.text(e,"person")).isEmpty())throw AoristException("${AoristContextContent.text(e,"id")}.person: для этого лица нет сохранённых ответов.")
        return record
    }
    private data class Inspection(
        val doc: JsonObject,
        val stored: AoristContextCatalogEntity?,
        val rows: List<AoristContextRow>,
        val fingerprint: String = "",
        val error: String? = null,
    )

    private fun row(node: JsonElement, kind: AoristContextKind, issue: String? = null) =
        AoristContextRow(
            AoristContextContent.previewField(node, "id").orEmpty(),
            AoristContextContent.previewField(node, "verbId").orEmpty(),
            AoristContextContent.previewField(node, "person").orEmpty(),
            AoristContextContent.previewField(node, "templateBg").orEmpty(),
            kind,
            issue,
        )

    private suspend fun inspect(bytes: ByteArray): Inspection {
        val doc = AoristContextContent.readDocument(bytes)
        val nodes = AoristContextContent.entryNodes(doc)
        val datasetId = AoristContextContent.text(doc, "datasetId")
        val linked = try {
            dataset(doc)
        } catch (error: AoristException) {
            return Inspection(doc, null, nodes.map { row(it, AoristContextKind.INVALID) }, error = error.message)
        }
        val stored = dao.catalog(datasetId)
        val existing = stored?.let { AoristContextContent.parse(it.document.toByteArray()) }
        if (existing != null && (existing["verbDatasetId"] != doc["verbDatasetId"] ||
                existing["verbDatasetRevision"] != doc["verbDatasetRevision"])) {
            val verbId = AoristContextContent.text(existing, "verbDatasetId")
            val revision = AoristContextContent.revision(existing, "verbDatasetRevision")
            return Inspection(doc, stored, nodes.map { row(it, AoristContextKind.CONFLICT) },
                error = "Набор $datasetId уже связан с набором глаголов $verbId, ревизия $revision.")
        }

        val storedById = existing?.let(AoristContextContent::entries).orEmpty()
            .associateBy { AoristContextContent.text(it, "id") }
        val idCounts = nodes.mapNotNull { AoristContextContent.previewField(it, "id") }
            .groupingBy { it }.eachCount()
        val rows = nodes.mapIndexed { index, node ->
            val path = "$.entries[$index]"
            try {
                val entry = AoristContextContent.validateExercise(node, path)
                val id = AoristContextContent.text(entry, "id")
                if (idCounts.getValue(id) > 1) throw AoristException("$path.id: повтор ID $id.")
                val verb = resolve(linked, entry)
                if (verb.entry["reflexiveParticle"] != JsonNull) {
                    throw AoristException("$path.verbId: возвратные глаголы не поддержаны контекстным форматом.")
                }
                val prior = storedById[id]
                when {
                    prior == null -> row(entry, AoristContextKind.NEW)
                    prior == entry -> row(entry, AoristContextKind.UNCHANGED)
                    else -> row(entry, AoristContextKind.CONFLICT)
                }
            } catch (error: AoristException) {
                row(node, AoristContextKind.INVALID, error.message)
            }
        }
        val fingerprint = AoristContent.hash(JsonArray(listOf(
            JsonPrimitive(AoristContent.hash(bytes)), JsonPrimitive(linked.version),
            stored?.let { JsonPrimitive(it.version) } ?: JsonNull,
        )))
        return Inspection(doc, stored, rows, fingerprint)
    }
    suspend fun preview(filename:String,bytes:ByteArray):AoristContextPreview {
        val copied=bytes.copyOf();val epoch=db.contentEpoch.get()
        return withContext(Dispatchers.Default){db.withContentTransaction {
            val id=UUID.randomUUID().toString();val expires=clock.millis()+30*60*1000
            try{val p=inspect(copied);AoristContextPreview(id,filename,p.rows,p.error,copied,p.fingerprint,expires,epoch)}
            catch(e:IllegalArgumentException){AoristContextPreview(id,filename,emptyList(),e.message?:"Неверный контекстный JSON.",copied,"",expires,epoch)}
        }}
    }
    suspend fun confirm(p:AoristContextPreview):AoristContextSummary=db.withContentTransaction {
        UUID.fromString(p.id)
        dao.receipt(p.id)?.let{r->require(r.fileHash==AoristContent.hash(p.bytes));return@withContentTransaction summary(r.summary)}
        if(!p.canConfirm)throw AoristException("Исправьте ошибки или конфликтующие ID перед импортом всего файла.")
        if(p.epoch!=db.contentEpoch.get()||clock.millis()>=p.expires)throw AoristException("Предпросмотр устарел. Выберите файл заново.")
        val checked=inspect(p.bytes)
        if(checked.error!=null||checked.fingerprint!=p.fingerprint||checked.rows!=p.rows)throw AoristException("Данные изменились после предпросмотра. Выберите файл заново.")
        val doc=checked.doc;val old=checked.stored?.let{AoristContextContent.parse(it.document.toByteArray())}
        val merged=linkedMapOf<String,JsonObject>()
        for(e in old?.let(AoristContextContent::entries).orEmpty()+AoristContextContent.entries(doc))merged.putIfAbsent(AoristContextContent.text(e,"id"),e)
        val revision=maxOf(AoristContextContent.revision(doc,"datasetRevision"),old?.let{AoristContextContent.revision(it,"datasetRevision")}?:0)
        val saved=JsonObject(doc+mapOf("entries" to JsonArray(merged.values.toList()),"datasetRevision" to JsonPrimitive(revision)))
        val text=AoristContent.canonical(saved).toString();AoristContextContent.parse(text.toByteArray())
        val datasetId=AoristContextContent.text(doc,"datasetId")
        if(checked.stored?.document!=text)dao.save(AoristContextCatalogEntity(datasetId,text,(checked.stored?.version?:-1)+1))
        val result=AoristContextSummary(datasetId,p.rows.count{it.kind==AoristContextKind.NEW},p.rows.count{it.kind==AoristContextKind.UNCHANGED},merged.size)
        dao.insertReceipt(AoristContextReceiptEntity(p.id,AoristContent.hash(p.bytes),buildJsonObject{put("datasetId",result.datasetId);put("added",result.added);put("unchanged",result.unchanged);put("total",result.total)}.toString()))
        result
    }
    private fun summary(text:String):AoristContextSummary {val e=AoristContent.strict(text).jsonObject
        return AoristContextSummary(AoristContextContent.text(e,"datasetId"),e.getValue("added").jsonPrimitive.int,e.getValue("unchanged").jsonPrimitive.int,e.getValue("total").jsonPrimitive.int)}
    internal suspend fun targets():List<AoristStoredTarget> {
        val targets=mutableListOf<AoristStoredTarget>();var error:AoristException?=null
        for(c in dao.catalogs())try{
            val doc=AoristContextContent.parse(c.document.toByteArray());val d=dataset(doc)
            val resolved=AoristContextContent.entries(doc).map{e->e to resolve(d,e)}
            val active=resolved.filter{!it.second.archived}
            if(active.any{it.second.entry["reflexiveParticle"]!=JsonNull})throw AoristException("Контекст содержит возвратный глагол; исправьте набор глаголов.")
            for((e,v)in active) {
                val person=AoristContextContent.text(e,"person");val form=verbs.forms(v.id).single{it.person==person}
                targets+=AoristStoredTarget(form.id,v.id,person,v.entry,AoristContextContent.single(doc,e))
            }
        }catch(e:AoristException){error=e}
        if(targets.isEmpty()&&error!=null)throw error
        return targets
    }
    internal suspend fun validateStored() {
        for(c in dao.catalogs()){
            val doc=AoristContextContent.parse(c.document.toByteArray());require(c.datasetId==AoristContextContent.text(doc,"datasetId")&&c.version>=0)
            val linked=verbs.dataset(AoristContextContent.text(doc,"verbDatasetId"))?:error("Missing context verb dataset")
            for(e in AoristContextContent.entries(doc))resolve(linked,e)
        }
        for(r in dao.receipts()){require(UUID.fromString(r.requestId).toString()==r.requestId&&r.fileHash.matches(Regex("[0-9a-f]{64}")))
            val s=summary(r.summary);require(s.added>=0&&s.unchanged>=0&&s.total>=s.added&&s.total>=s.unchanged);AoristContent.identifier(s.datasetId)}
    }
}
