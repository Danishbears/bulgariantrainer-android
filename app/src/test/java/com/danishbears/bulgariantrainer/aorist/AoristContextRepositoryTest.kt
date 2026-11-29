package com.danishbears.bulgariantrainer.aorist

import android.app.Application
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.test.core.app.ApplicationProvider
import com.danishbears.bulgariantrainer.backup.*
import com.danishbears.bulgariantrainer.data.*
import java.time.*
import java.util.UUID
import kotlin.random.Random
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.json.*
import org.junit.*
import org.junit.Assert.*
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.SQLiteMode

@RunWith(RobolectricTestRunner::class) @Config(sdk=[28],application=Application::class) @SQLiteMode(SQLiteMode.Mode.NATIVE)
class AoristContextRepositoryTest {
    private lateinit var app:Context;private lateinit var db:TrainerDatabase;private lateinit var verbs:AoristRepository
    private lateinit var contexts:AoristContextRepository;private lateinit var practice:AoristPracticeRepository;private lateinit var backup:BackupRepository
    private val filename="context-${UUID.randomUUID()}.db";private var at=Instant.parse("2026-11-29T12:00:00Z")
    private val clock=object:Clock(){override fun getZone()=ZoneOffset.UTC;override fun withZone(zone:ZoneId)=this;override fun instant()=at}
    private val ordered=object:Random(){override fun nextBits(bitCount:Int)=0;override fun nextInt(until:Int)=until-1}
    @Before fun setup(){app=ApplicationProvider.getApplicationContext();open()}
    private fun open(){db=Room.databaseBuilder(app,TrainerDatabase::class.java,filename).setJournalMode(RoomDatabase.JournalMode.WRITE_AHEAD_LOGGING).addMigrations(MIGRATION_11_12).build()
        verbs=AoristRepository(db,clock);contexts=AoristContextRepository(db,clock);practice=AoristPracticeRepository(db,clock,ordered);backup=BackupRepository(app,db,clock)}
    @After fun close(){db.close();app.deleteDatabase(filename)}
    private fun resource(name:String)=javaClass.classLoader!!.getResourceAsStream(name)!!.use{it.readBytes()}
    private fun fixture()=resource("bulgarian_aorist_context.json")
    private fun root()=AoristContextContent.parse(fixture())
    private suspend fun seedVerbs(){val p=verbs.preview("verbs.json",resource("bulgarian_aorist_40.json"));verbs.confirm(p,p.changes.map{it.externalId}.toSet())}
    private suspend fun seedContext(bytes:ByteArray=fixture()):AoristContextSummary{val p=contexts.preview("context.json",bytes);assertNull(p.error);return contexts.confirm(p)}
    private fun settings(size:Int=10)=AoristSettings(size=size,persons=AoristContent.persons,exercise=AoristExercise.CONTEXT_TYPED)
    private suspend fun start(size:Int=10)=practice.start(UUID.randomUUID().toString(),settings(size))
    private suspend fun reject(block:suspend()->Unit){try{block();fail("must reject")}catch(_:IllegalArgumentException){}}
    private fun sign(root:JsonObject)=JsonObject(root+("sha256" to JsonPrimitive(BackupFormat.digest(root)))).toString().toByteArray()
    @Test fun actualFortyFixtureImportsOnlyAfterConfirmationAndSameFileNeverDuplicatesContentOrTargets()=runBlocking<Unit>{
        assertEquals("f69608c468c88486e24c432dface50e1070d0d58d4a5e82fe67336b81e941864",AoristContent.hash(fixture()))
        assertEquals(40,AoristContextContent.entries(root()).size);assertEquals(0,practice.availability(settings()).eligible)
        val missing=contexts.preview("context.json",fixture());assertTrue(missing.error.orEmpty().contains("bg-aorist-core-40, ревизия 1"));assertEquals(40,missing.rows.count{it.kind==AoristContextKind.INVALID});reject{contexts.confirm(missing)}
        seedVerbs();val before=backup.snapshot();val p=contexts.preview("context.json",fixture())
        assertEquals(40,p.rows.count{it.kind==AoristContextKind.NEW});assertArrayEquals(before,backup.snapshot())
        val result=contexts.confirm(p);assertEquals(AoristContextSummary("bg-aorist-context-pilot",40,0,40),result)
        assertEquals(result,contexts.confirm(p));assertEquals(40,practice.availability(settings()).eligible)
        val formIds=db.aoristDao().allIds().flatMap{db.aoristDao().forms(it)}
        val repeat=contexts.preview("again.json",byteArrayOf(0xef.toByte(),0xbb.toByte(),0xbf.toByte())+fixture())
        assertEquals(40,repeat.rows.count{it.kind==AoristContextKind.UNCHANGED});assertEquals(0,contexts.confirm(repeat).added)
        assertEquals(formIds,db.aoristDao().allIds().flatMap{db.aoristDao().forms(it)})
        val planned=start();assertEquals(10,planned.total)
        val graph=db.aoristPracticeDao().graph(planned.id)!!
        assertEquals(10,graph.questions.map{it.question.contextKey}.distinct().size)
        assertTrue(graph.questions.all{it.question.contextSnapshot!=null})
        assertTrue(db.aoristPracticeDao().progressRows().isEmpty())
    }
    @Test fun realPilotExpandsToFortyWithoutChangingAnActiveSessionOrAddingDuplicates() = runBlocking<Unit> {
        seedVerbs()
        val pilot = resource("bulgarian_aorist_context_pilot.json")
        assertEquals("365ef1178ff68d0fa67e51f7a31fa5e3ce42c4a1fe3abd78f59cb11ad15ff6f0", AoristContent.hash(pilot))
        assertEquals(AoristContextSummary("bg-aorist-context-pilot", 7, 0, 7), seedContext(pilot))
        assertEquals(7, practice.availability(settings()).eligible)

        val session = start(2)
        val first = requireNotNull(session.question)
        practice.submitTyped(session.id, first.id, "ответ из пилотного занятия")
        val second = requireNotNull(practice.next(session.id, first.id).question)
        practice.saveDraft(session.id, second.id, "черновик", null, 1)
        val expectedSession = practice.get(session.id)
        val expectedGraph = db.aoristPracticeDao().graph(session.id)
        val before = backup.snapshot()

        val preview = contexts.preview("bulgarian_aorist_context.json", fixture())
        assertTrue(preview.canConfirm)
        assertEquals(33, preview.rows.count { it.kind == AoristContextKind.NEW })
        assertEquals(7, preview.rows.count { it.kind == AoristContextKind.UNCHANGED })
        assertArrayEquals(before, backup.snapshot())
        assertEquals(AoristContextSummary("bg-aorist-context-pilot", 33, 7, 40), contexts.confirm(preview))
        assertEquals(40, practice.availability(settings()).eligible)
        assertEquals(expectedGraph, db.aoristPracticeDao().graph(session.id))

        val repeat = contexts.preview("bulgarian_aorist_context.json", fixture())
        assertEquals(AoristContextSummary("bg-aorist-context-pilot", 0, 40, 40), contexts.confirm(repeat))
        db.close()
        open()
        assertEquals(40, practice.availability(settings()).eligible)
        assertEquals(expectedSession, practice.restore())
        assertEquals(expectedGraph, db.aoristPracticeDao().graph(session.id))
    }

    @Test fun malformedEncodingVersionsReferencesBlankCountsAndConflictsBlockWholeFile()=runBlocking<Unit>{
        seedVerbs();seedContext();val before=backup.snapshot();val root=root();val entries=AoristContextContent.entries(root)
        fun altered(e:JsonObject)=JsonObject(root+("entries" to JsonArray(listOf(e)))).toString().toByteArray()
        val first=entries.first()
        val inputs=listOf(byteArrayOf(0xc3.toByte(),0x28),"{} {}".toByteArray(),"{\"format\":1,\"format\":2}".toByteArray(),
            JsonObject(root+("formatVersion" to JsonPrimitive(2))).toString().toByteArray(),
            JsonObject(root+("verbDatasetRevision" to JsonPrimitive(2))).toString().toByteArray(),
            JsonObject(root+("verbDatasetId" to JsonPrimitive("wrong-dataset"))).toString().toByteArray(),
            JsonObject(root+("entries" to JsonArray(listOf(first,first)))).toString().toByteArray(),
            altered(JsonObject(first+("templateBg" to JsonPrimitive("Без пропуск.")))),
            altered(JsonObject(first+("templateBg" to JsonPrimitive("Четири ____.")))),
            altered(JsonObject(first+("templateBg" to JsonPrimitive("___ и ___.")))),
            altered(JsonObject(first+("translationRu" to JsonPrimitive(" ")))),
            altered(JsonObject(first+("feedbackRu" to JsonNull))),altered(JsonObject(first+("person" to JsonPrimitive("4sg")))),
            altered(JsonObject(first+("verbId" to JsonPrimitive("missing")))),altered(JsonObject(first+("verbId" to JsonPrimitive("bgaor-029")))),
            altered(JsonObject(first+("answers" to JsonArray(listOf(JsonPrimitive("пих")))))))
        for(bytes in inputs){val p=contexts.preview("invalid.json",bytes);assertTrue(p.error!=null||p.rows.any{it.kind==AoristContextKind.INVALID});reject{contexts.confirm(p)};assertArrayEquals(before,backup.snapshot())}
        val conflict=JsonObject(first+("translationRu" to JsonPrimitive("Другой перевод.")))
        val added=JsonObject(first+("id" to JsonPrimitive("new-id")))
        val p=contexts.preview("conflict.json",JsonObject(root+("entries" to JsonArray(listOf(conflict,added)))).toString().toByteArray())
        assertEquals(1,p.rows.count{it.kind==AoristContextKind.CONFLICT});assertEquals(1,p.rows.count{it.kind==AoristContextKind.NEW})
        reject{contexts.confirm(p)};assertArrayEquals(before,backup.snapshot())
    }
    @Test fun mixedPreviewReportsAllStatusesAndMarksEveryDuplicateWithoutWriting() = runBlocking<Unit> {
        seedVerbs()
        seedContext()
        val before = backup.snapshot()
        val original = AoristContextContent.entries(root())
        val unchanged = original[0]
        val new = JsonObject(original[1] + ("id" to JsonPrimitive("new")))
        val conflict = JsonObject(original[2] + ("translationRu" to JsonPrimitive("Другой перевод.")))
        val badReference = JsonObject(original[3] + ("verbId" to JsonPrimitive("missing")))
        val duplicate = JsonObject(original[4] + ("id" to JsonPrimitive("duplicate")))
        val nodes = JsonArray(listOf(unchanged, new, conflict, badReference, JsonNull, duplicate, duplicate))
        val bytes = JsonObject(root() + ("entries" to nodes)).toString().toByteArray()
        val preview = contexts.preview("mixed.json", bytes)

        assertNull(preview.error)
        assertFalse(preview.canConfirm)
        assertEquals(listOf(AoristContextKind.UNCHANGED, AoristContextKind.NEW,
            AoristContextKind.CONFLICT) + List(4) { AoristContextKind.INVALID },
            preview.rows.map { it.kind })
        assertTrue(preview.rows[3].issue.orEmpty().contains("missing"))
        assertTrue(preview.rows[4].issue.orEmpty().contains("entries[4]"))
        assertTrue(preview.rows.takeLast(2).all { it.issue.orEmpty().contains("повтор ID") })
        assertArrayEquals(before, backup.snapshot())
        reject { contexts.confirm(preview) }
        assertArrayEquals(before, backup.snapshot())
    }

    @Test fun newerContextRevisionAddsOnlyNewIdsAndLeavesStartedSessionAndProgressIntact() = runBlocking<Unit> {
        seedVerbs()
        seedContext()
        val ordinary = practice.start(UUID.randomUUID().toString(), AoristSettings(size = 1))
        practice.submitTyped(ordinary.id, ordinary.question!!.id, "неверный ответ")
        val progress = db.aoristPracticeDao().progressRows()
        val schedules = db.aoristPracticeDao().schedules()
        val active = start()
        val original = root()
        val entries = AoristContextContent.entries(original)
        val new = JsonObject(entries.first() + ("id" to JsonPrimitive("added-in-revision-3")))
        val bytes = JsonObject(original + mapOf("datasetRevision" to JsonPrimitive(3),
            "entries" to JsonArray(entries + new))).toString().toByteArray()

        val preview = contexts.preview("revision-3.json", bytes)
        assertTrue(preview.canConfirm)
        assertEquals(40, preview.rows.count { it.kind == AoristContextKind.UNCHANGED })
        assertEquals(40, practice.availability(settings()).eligible)
        assertEquals(AoristContextSummary("bg-aorist-context-pilot", 1, 40, 41), contexts.confirm(preview))
        assertEquals(41, practice.availability(settings()).eligible)
        assertEquals(0, contexts.confirm(contexts.preview("revision-2.json", fixture())).added)

        db.close()
        open()
        assertEquals(41, practice.availability(settings()).eligible)
        assertEquals(active, practice.restore(active.id))
        assertEquals(progress, db.aoristPracticeDao().progressRows())
        assertEquals(schedules, db.aoristPracticeDao().schedules())
        val catalog = db.aoristContextDao().catalog("bg-aorist-context-pilot")!!
        assertEquals(3L, AoristContextContent.revision(AoristContextContent.parse(catalog.document.toByteArray()), "datasetRevision"))
    }

    @Test fun gradingUsesFrozenVerbArrayHidesTranslationUntilSubmissionAndNeverChangesOtherProgress()=runBlocking<Unit>{
        seedVerbs();seedContext()
        val base=practice.start(UUID.randomUUID().toString(),AoristSettings(size=1));practice.submitTyped(base.id,base.question!!.id,"неверный ответ")
        val progress=db.aoristPracticeDao().progressRows();val schedules=db.aoristPracticeDao().schedules()
        val initial=start(2);val q=initial.question!!
        assertEquals("пия",q.prompt.lemma);assertEquals("",q.prompt.russian);assertEquals("Тази сутрин аз ___ билков чай преди работа.",q.prompt.templateBg)
        assertNull(q.feedback);val before=backup.snapshot();reject{practice.reveal(initial.id,q.id)};assertArrayEquals(before,backup.snapshot())
        val correct=practice.submitTyped(initial.id,q.id,"  ПИ́Х  ")
        assertEquals(AoristOutcome.CORRECT,correct.question!!.feedback!!.outcome)
        val feedback=correct.question!!.feedback!!;assertEquals("Сегодня утром я выпил травяной чай перед работой.",AoristContextContent.text(feedback.context!!,"translationRu"))
        assertEquals("Тази сутрин аз пих билков чай преди работа.",AoristContextContent.text(feedback.context,"templateBg").replace("___",feedback.accepted.first()))
        assertEquals(correct,practice.submitTyped(initial.id,q.id,"  ПИ́Х  "));reject{practice.submitTyped(initial.id,q.id,"пиях")}
        val second=practice.next(initial.id,q.id);practice.submitTyped(second.id,second.question!!.id,"ядеше")
        val wrong=start(1);assertEquals(AoristOutcome.INCORRECT,practice.submitTyped(wrong.id,wrong.question!!.id,"пиях").question!!.feedback!!.outcome)
        assertEquals(progress,db.aoristPracticeDao().progressRows());assertEquals(schedules,db.aoristPracticeDao().schedules())
        assertNull(practice.progress(q.verbId,"1sg",AoristExercise.CONTEXT_TYPED))
        val stats=AoristStatisticsRepository(db,clock).overview().exercises
        assertEquals(AoristStatisticsCounts(3,1,2,0,0),stats.getValue(AoristExercise.CONTEXT_TYPED));assertEquals(1L,stats.getValue(AoristExercise.TYPED).answered)
        practice.validateStored()
    }
    @Test fun reopenRecoversDraftOrderAndContextSnapshotDespiteEditsAndDifferentCatalogsMayShareAVerbSlot()=runBlocking<Unit>{
        seedVerbs();seedContext();val s=start(2);val q=s.question!!
        practice.saveDraft(s.id,q.id,"черновик",null,1);val saved=practice.get(s.id)
        val v=verbs.get(q.verbId);val forms=v.entry.getValue("forms").jsonObject
        verbs.update(v.id,v.version,JsonObject(v.entry+("forms" to JsonObject(forms+("1sg" to JsonArray(listOf(JsonPrimitive("синтетичен тестов отговор"))))))))
        db.close();open();assertEquals(saved,practice.restore(s.id));assertEquals(AoristOutcome.CORRECT,practice.submitTyped(s.id,q.id,"пих").question!!.feedback!!.outcome)
        val root=root();val first=AoristContextContent.entries(root).first()
        seedContext(JsonObject(root+mapOf("datasetId" to JsonPrimitive("a-other"),"entries" to JsonArray(listOf(first)))).toString().toByteArray())
        val two=start(2);val questions=db.aoristPracticeDao().graph(two.id)!!.questions
        assertEquals(1,questions.map{it.question.formId}.distinct().size);assertEquals(2,questions.map{it.question.contextKey}.distinct().size)
        practice.validateStored()
    }
    @Test fun staleAndExpiredPreviewsAndLateReceiptFailureNeverPartiallyWrite()=runBlocking<Unit>{
        seedVerbs();val pending=contexts.preview("fixture.json",fixture());val first=verbs.list().rows.first()
        verbs.update(first.id,first.version,JsonObject(first.entry+("note" to JsonPrimitive("edited"))));reject{contexts.confirm(pending)}
        val expiring=contexts.preview("fixture.json",fixture());at=at.plusSeconds(1800);reject{contexts.confirm(expiring)}
        val p=contexts.preview("fixture.json",fixture());val before=backup.snapshot()
        db.openHelper.writableDatabase.execSQL("CREATE TRIGGER fail_context_receipt BEFORE INSERT ON aorist_context_receipts BEGIN SELECT RAISE(ABORT,'fixture'); END")
        try{contexts.confirm(p);fail("rollback")}catch(_:android.database.sqlite.SQLiteException){}
        assertArrayEquals(before,backup.snapshot());db.openHelper.writableDatabase.execSQL("DROP TRIGGER fail_context_receipt")
        contexts.confirm(p);assertEquals(40,practice.availability(settings()).eligible)
    }
    @Test fun fullV6RestoresUnfinishedContextWhileRealV5RetainsOldAoristButExplicitlyClearsContext()=runBlocking<Unit>{
        seedVerbs();val oldSession=practice.start(UUID.randomUUID().toString(),AoristSettings(size=1));practice.submitTyped(oldSession.id,oldSession.question!!.id,"старый ответ")
        val base=BackupFormat.decode(backup.snapshot());val oldTables=JsonObject(base.getValue("tables").jsonObject.filterKeys{it in BackupFormat.practiceOnlyTables}.mapValues{(name,rows)->
            if(name=="aorist_questions")JsonArray(rows.jsonArray.map{JsonObject(it.jsonObject-setOf("contextKey","contextSnapshot"))})else rows})
        val oldV5=sign(JsonObject(base+mapOf("formatVersion" to JsonPrimitive(5),"schemaVersion" to JsonPrimitive(11),"tables" to oldTables)))
        seedContext();val s=start(2);practice.saveDraft(s.id,s.question!!.id,"неотправленный ответ",null,1);val saved=practice.get(s.id)
        val bytes=backup.snapshot();val frozen=backup.prepare(bytes);assertEquals(6,frozen.summary.sourceFormatVersion);assertEquals(40,frozen.summary.contextExercises)
        practice.submitTyped(s.id,s.question!!.id,"пих");backup.restore(frozen);db.close();open();assertEquals(saved,practice.get(s.id));assertArrayEquals(bytes,backup.snapshot())
        val old=backup.prepare(oldV5);assertEquals(5,old.summary.sourceFormatVersion);assertArrayEquals(bytes,backup.snapshot())
        backup.restore(old);assertTrue(db.aoristContextDao().catalogs().isEmpty());assertEquals(1L,AoristStatisticsRepository(db,clock).overview().counts.answered)
        assertEquals(0L,AoristStatisticsRepository(db,clock).overview().exercises.getValue(AoristExercise.CONTEXT_TYPED).answered)
        backup.restore(frozen);assertEquals(saved,practice.get(s.id))
        val current=BackupFormat.decode(bytes);val tables=current.getValue("tables").jsonObject;val rows=tables.getValue("aorist_questions").jsonArray.map{row->
            if(row.jsonObject["contextSnapshot"]!=JsonNull)JsonObject(row.jsonObject+("contextSnapshot" to JsonPrimitive("{}")))else row}
        val invalidSnapshot=sign(JsonObject(current+("tables" to JsonObject(tables+("aorist_questions" to JsonArray(rows))))))
        try{backup.prepare(invalidSnapshot);fail("bad snapshot")}catch(_:BackupException){}
        assertArrayEquals(bytes,backup.snapshot())
        db.openHelper.writableDatabase.execSQL("CREATE TRIGGER fail_context_restore BEFORE INSERT ON aorist_context_catalogs BEGIN SELECT RAISE(ABORT,'fixture'); END")
        try{backup.restore(frozen);fail("late rollback")}catch(e:BackupException){assertEquals(BackupError.RESTORE_FAILED,e.code)}
        assertArrayEquals(bytes,backup.snapshot())
    }
    @Test fun exportedSchemaElevenMigratesAllOldRowsAndIdentifiersWithoutImportingContext()=runBlocking<Unit>{
        seedVerbs();val s=practice.start(UUID.randomUUID().toString(),AoristSettings(size=1));practice.submitTyped(s.id,s.question!!.id,"старый ответ")
        VocabularyRepository(db,clock).create(WordInput("дума",listOf(TranslationInput("слово"))))
        val before=BackupFormat.decode(backup.snapshot());db.close();app.deleteDatabase(filename)
        val path=app.getDatabasePath(filename);path.parentFile!!.mkdirs()
        SQLiteDatabase.openOrCreateDatabase(path,null).use{sql->
            val schema=AoristContent.strict(resource("com.danishbears.bulgariantrainer.data.TrainerDatabase/11.json").toString(Charsets.UTF_8)).jsonObject.getValue("database").jsonObject
            for(value in schema.getValue("entities").jsonArray){val e=value.jsonObject;val table=e.getValue("tableName").jsonPrimitive.content
                sql.execSQL(e.getValue("createSql").jsonPrimitive.content.replace("\${TABLE_NAME}",table))
                for(index in e["indices"]?.jsonArray.orEmpty())sql.execSQL(index.jsonObject.getValue("createSql").jsonPrimitive.content.replace("\${TABLE_NAME}",table))
                for(valueRow in before.getValue("tables").jsonObject.getValue(table).jsonArray){val row=valueRow.jsonObject.filterKeys{it !in setOf("contextKey","contextSnapshot")};val cols=row.keys.toList()
                    val values:Array<Any?> =cols.map{k->val p=row.getValue(k);if(p==JsonNull)null else if(p.jsonPrimitive.isString)p.jsonPrimitive.content else p.jsonPrimitive.long}.toTypedArray()
                    sql.execSQL("INSERT INTO `$table` (${cols.joinToString(","){"`$it`"}}) VALUES (${cols.joinToString(","){"?"}})",values)}
            }
            for(table in BackupFormat.sequences){val n=before.getValue("sequences").jsonObject.getValue(table).jsonPrimitive.long
                sql.execSQL("DELETE FROM sqlite_sequence WHERE name=?",arrayOf(table));sql.execSQL("INSERT INTO sqlite_sequence(name,seq) VALUES(?,?)",arrayOf<Any>(table,n+100))}
            sql.version=11
        }
        open();assertEquals(12,db.openHelper.writableDatabase.version)
        val after=BackupFormat.decode(backup.snapshot())
        assertEquals(before.getValue("tables").jsonObject.filterKeys{it in BackupFormat.practiceOnlyTables},after.getValue("tables").jsonObject.filterKeys{it in BackupFormat.practiceOnlyTables})
        assertTrue(db.aoristContextDao().catalogs().isEmpty());assertEquals(0,practice.availability(settings()).eligible)
        for(table in BackupFormat.sequences)assertEquals(before.getValue("sequences").jsonObject.getValue(table).jsonPrimitive.long+100,after.getValue("sequences").jsonObject.getValue(table).jsonPrimitive.long)
        assertEquals(1,practice.get(s.id).incorrect)
    }
}
