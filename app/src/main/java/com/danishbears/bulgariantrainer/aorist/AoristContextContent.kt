package com.danishbears.bulgariantrainer.aorist

import java.nio.ByteBuffer
import java.nio.charset.CodingErrorAction
import kotlinx.serialization.json.*

/** Web f229ca8 context JSON v1; contains prompts, never an independent answer bank. */
internal object AoristContextContent {
    const val FORMAT="bulgariantrainer.aorist-context"
    private val fields=setOf("format","formatVersion","datasetId","datasetRevision","verbDatasetId","verbDatasetRevision","language","translationLanguage","entries")
    private val entryFields=setOf("id","verbId","person","templateBg","translationRu","feedbackRu")
    fun parse(bytes:ByteArray):JsonObject {
        if(bytes.size>AoristContent.MAX_BYTES)throw AoristException("Максимум — 1 МиБ.")
        val text=try{Charsets.UTF_8.newDecoder().onMalformedInput(CodingErrorAction.REPORT).onUnmappableCharacter(CodingErrorAction.REPORT)
            .decode(ByteBuffer.wrap(bytes)).toString().removePrefix("\uFEFF")}catch(_:Exception){throw AoristException("$: нужен UTF-8.")}
        val root=AoristContent.strict(text) as? JsonObject?:throw AoristException("$: ожидается объект JSON.")
        validate(root);return root
    }
    fun entries(root:JsonObject)=root.getValue("entries").jsonArray.map{it.jsonObject}
    fun revision(root:JsonObject,key:String):Long {
        val v=root[key] as? JsonPrimitive
        return v?.takeIf{!it.isString&&it.content.matches(Regex("[0-9]+"))}?.longOrNull?.takeIf{it in 1..Int.MAX_VALUE.toLong()}
            ?:throw AoristException("$.$key: нужно положительное целое число.")
    }
    fun text(root:JsonObject,key:String)=AoristContent.text(root,key)
    private fun required(e:JsonObject,key:String,path:String,max:Int=4000):String {
        val v=e[key] as? JsonPrimitive
        val s=v?.takeIf{it.isString}?.content?:throw AoristException("$path.$key: нужна строка.")
        if(AoristContent.key(s).isEmpty()||s.length>max)throw AoristException("$path.$key: нужен непустой текст до $max знаков.")
        return s
    }
    fun validate(root:JsonObject) {
        require(root.keys==fields){"$: неизвестные или отсутствующие поля контекстного JSON."}
        if(root["format"]!=JsonPrimitive(FORMAT)||root["formatVersion"]!=JsonPrimitive(1))throw AoristException("$.formatVersion: нужен $FORMAT, целая версия 1.")
        for(k in listOf("datasetId","verbDatasetId"))AoristContent.identifier(required(root,k,"$",100))
        revision(root,"datasetRevision");revision(root,"verbDatasetRevision")
        if(root["language"]!=JsonPrimitive("bg")||root["translationLanguage"]!=JsonPrimitive("ru"))throw AoristException("$: нужны language=bg и translationLanguage=ru.")
        val entries=root["entries"] as? JsonArray?:throw AoristException("$.entries: нужен массив.")
        if(entries.isEmpty()||entries.size>1000)throw AoristException("$.entries: от 1 до 1000 упражнений.")
        val ids=mutableSetOf<String>()
        for((i,node)in entries.withIndex()) {
            val path="$.entries[$i]";val e=node as? JsonObject?:throw AoristException("$path: нужен объект.")
            if(e.keys-entryFields!=emptySet<String>()||!e.keys.containsAll(entryFields-"feedbackRu"))throw AoristException("$path: неизвестные или отсутствующие поля.")
            val id=required(e,"id",path,100)
            if(id!=id.trim()||!ids.add(id))throw AoristException("$path.id: повтор ID или пробелы по краям.")
            required(e,"verbId",path,100)
            if(required(e,"person",path) !in AoristContent.persons)throw AoristException("$path.person: нужно одно из шести лиц.")
            val template=required(e,"templateBg",path);val blank=template.indexOf("___")
            if(blank<0||template.indexOf("___",blank+1)>=0)throw AoristException("$path.templateBg: нужен ровно один пропуск ___.")
            required(e,"translationRu",path)
            if("feedbackRu" in e)required(e,"feedbackRu",path)
        }
    }
    fun single(root:JsonObject,e:JsonObject)=JsonObject(root+("entries" to JsonArray(listOf(e))))
    fun key(root:JsonObject,e:JsonObject)=JsonArray(listOf(JsonPrimitive(text(root,"datasetId")),JsonPrimitive(text(e,"id")))).toString()
    fun snapshot(text:String):JsonObject=parse(text.toByteArray(Charsets.UTF_8)).also{require(entries(it).size==1)}
}
