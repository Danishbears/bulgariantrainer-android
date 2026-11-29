package com.danishbears.bulgariantrainer.ui

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Looper
import androidx.activity.ComponentActivity
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.unit.dp
import com.danishbears.bulgariantrainer.BulgarianTrainerApplication
import com.danishbears.bulgariantrainer.R
import com.danishbears.bulgariantrainer.aorist.*
import com.danishbears.bulgariantrainer.pronunciation.*
import java.io.ByteArrayInputStream
import java.io.IOException
import java.io.InputStream
import kotlinx.coroutines.*
import kotlinx.serialization.json.*
import org.junit.*
import org.junit.Assert.*
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.*
import org.robolectric.shadows.ShadowContentResolver

/** Native Compose plus real document/Room flow under Robolectric; no physical-device claim. */
@RunWith(RobolectricTestRunner::class)
@Config(sdk=[28],application=BulgarianTrainerApplication::class,qualifiers="ru-rRU-w320dp-h640dp")
@GraphicsMode(GraphicsMode.Mode.NATIVE) @LooperMode(LooperMode.Mode.PAUSED) @SQLiteMode(SQLiteMode.Mode.NATIVE)
class AoristContextComposeTest {
    @get:Rule val compose=createAndroidComposeRule<ComponentActivity>()
    private val app get()=compose.activity.application as BulgarianTrainerApplication
    private val scope=CoroutineScope(SupervisorJob()+Dispatchers.Main.immediate)
    private val fake=FakeTtsAdapter();private lateinit var speech:BulgarianPronunciation
    @Before fun setup(){speech=BulgarianPronunciation(scope,{fake});speech.initialize();fake.initialized!!(true)}
    @After fun close(){speech.close();scope.cancel()}
    private fun bytes()=javaClass.classLoader!!.getResourceAsStream("bulgarian_aorist_context.json")!!.use{it.readBytes()}
    private fun text(id:Int)=app.getString(id)
    private fun awaitText(value:String,enabled:Boolean=false){val matcher=if(enabled)hasText(value) and isEnabled()else hasText(value)
        compose.waitUntil(20_000){shadowOf(Looper.getMainLooper()).idle();compose.waitForIdle()
            if(compose.onAllNodes(matcher).fetchSemanticsNodes().isEmpty())try{compose.onNode(hasScrollToIndexAction()).performScrollToNode(matcher)}catch(_:AssertionError){}
            compose.onAllNodes(matcher).fetchSemanticsNodes().isNotEmpty()}}
    private fun click(id:Int){val value=text(id);awaitText(value,true);compose.onNodeWithText(value).performScrollTo();awaitText(value,true);compose.onNode(hasText(value) and isEnabled()).performClick()}
    private fun back(){compose.runOnIdle{compose.activity.onBackPressedDispatcher.onBackPressed()}}
    @Test fun contextHidesTranslationNotesAndAudioUntilGradingThenCompletesWithApprovedForm() {
        val entry=AoristContextContent.entries(AoristContextContent.parse(bytes())).first()
        val core=AoristContent.strict(javaClass.classLoader!!.getResourceAsStream("bulgarian_aorist_40.json")!!.bufferedReader().use{it.readText()}).jsonObject.getValue("entries").jsonArray.single{it.jsonObject["lemma"]==JsonPrimitive("пия")}.jsonObject
        var input by mutableStateOf("");var next=0
        var q by mutableStateOf(AoristQuestion(1,34,1,1,AoristExercise.CONTEXT_TYPED,AoristPrompt("пия","","1sg",AoristContextContent.text(entry,"templateBg")),emptyList(),"",null,0,null))
        compose.setContent{MaterialTheme{CompositionLocalProvider(LocalPronunciation provides speech){Column(Modifier.width(320.dp).verticalScroll(rememberScrollState())){
            AoristQuestionCard(1,q,input,null,true,{input=it},{},{q=q.copy(feedback=AoristFeedback(AoristOutcome.INCORRECT,input,null,listOf("пих"),core,entry))},{fail("context reveal must be absent")},{next++})
        }}}}
        compose.onNodeWithText(AoristContextContent.text(entry,"templateBg")).assertExists()
        compose.onNodeWithText("Глагол: пия").assertExists();compose.onNodeWithText("Лицо: аз").assertExists()
        val before=compose.onRoot(useUnmergedTree=true).printToString()
        assertFalse(before.contains(AoristContextContent.text(entry,"translationRu")));assertFalse(before.contains(AoristContextContent.text(entry,"feedbackRu")))
        compose.onNodeWithText(text(R.string.flash_reveal)).assertDoesNotExist()
        compose.onNodeWithText(text(R.string.typing_submit)).assertIsNotEnabled()
        compose.onNodeWithText(text(R.string.ap_answer)).performScrollTo().performTextInput("пиях")
        compose.onNodeWithText(text(R.string.ap_answer)).performImeAction()
        val completed="Тази сутрин аз пих билков чай преди работа."
        compose.onNodeWithText(completed).assertExists();compose.onNodeWithText(app.getString(R.string.aoc_translation,AoristContextContent.text(entry,"translationRu"))).assertExists()
        compose.onNodeWithText(AoristContextContent.text(entry,"feedbackRu")).assertExists()
        compose.onNodeWithContentDescription(app.getString(R.string.pronunciation_listen_label,completed)).performScrollTo().performClick()
        compose.runOnIdle{assertEquals(completed,fake.spoken.single().text);assertEquals(0,next)}
        compose.onNodeWithText(text(R.string.ap_next)).performScrollTo().performClick();compose.runOnIdle{assertEquals(1,next)}
    }
    @Test fun explicitDocumentImportPracticeDraftBackResumeAndResultsAreUsableWithoutBundledContexts(){
        runBlocking{val p=app.aorist.preview("verbs.json",app.assets.open("bulgarian_aorist_40.json").use{it.readBytes()});app.aorist.confirm(p,p.changes.map{it.externalId}.toSet())}
        val settings=AoristSettings(size=1,persons=AoristContent.persons,exercise=AoristExercise.CONTEXT_TYPED)
        assertEquals(0,runBlocking{app.aoristPractice.availability(settings).eligible})
        ShadowContentResolver.registerProviderInternal("aorist-context-ui",Robolectric.buildContentProvider(FixtureDocuments::class.java).create().get())
        val uri=Uri.parse("content://aorist-context-ui/bulgarian_aorist_context.json");shadowOf(app.contentResolver).registerInputStream(uri,ByteArrayInputStream(bytes()))
        compose.setContent{MaterialTheme{CompositionLocalProvider(LocalPronunciation provides speech){TrainerApp(app.vocabulary,app.transfer,app.flashcards,app.typing,app.sentences,app.sentencePractice,app.statistics)}}}
        val invalid = Uri.parse("content://aorist-context-ui/invalid.json")
        val unreadable = Uri.parse("content://aorist-context-ui/unreadable.json")
        shadowOf(app.contentResolver).registerInputStream(invalid, ByteArrayInputStream("{invalid".toByteArray()))
        shadowOf(app.contentResolver).registerInputStream(unreadable, object : InputStream() {
            override fun read(): Int = throw IOException("Fixture read failure")
        })
        fun chooseDocument(result: Uri?) {
            click(R.string.aoc_choose)
            compose.runOnIdle {
                val activity = shadowOf(compose.activity)
                val request = activity.nextStartedActivityForResult
                assertEquals(Intent.ACTION_OPEN_DOCUMENT, request.intent.action)
                activity.receiveResult(request.intent, if (result == null) Activity.RESULT_CANCELED else Activity.RESULT_OK,
                    result?.let { Intent().setData(it) } ?: Intent())
            }
        }

        awaitText(text(R.string.total_words))
        compose.onNodeWithText(text(R.string.transfer)).performClick()
        awaitText(text(R.string.transfer_title))
        click(R.string.aoc_import)
        chooseDocument(null)
        awaitText(text(R.string.aoc_picker_cancelled))
        chooseDocument(unreadable)
        awaitText(text(R.string.aoc_read_error))
        chooseDocument(invalid)
        awaitText("Некорректный JSON: структура, повтор ключа или символы Unicode.")
        awaitText(text(R.string.aoc_confirm))
        compose.onNodeWithText(text(R.string.aoc_confirm)).assertIsNotEnabled()
        chooseDocument(uri)
        awaitText(app.getString(R.string.aoc_preview, 40, 0, 0, 0))
        assertEquals(0, runBlocking { app.aoristPractice.availability(settings).eligible })

        click(R.string.aoc_confirm)
        compose.onNodeWithText(text(R.string.aoc_save)).performClick()
        awaitText(app.getString(R.string.aoc_summary, 40, 0, 40))
        click(R.string.aoc_open_practice)
        awaitText(text(R.string.aoc_size))
        click(R.string.aoc_import)
        awaitText(text(R.string.aoc_choose))
        back()
        awaitText(text(R.string.aoc_size));compose.onNodeWithText(text(R.string.aoc_size)).performScrollTo().performTextReplacement("1")
        click(R.string.flash_start);awaitText(text(R.string.aoc_instruction))
        val s=runBlocking{app.aoristPractice.restore()!!};val q=s.question!!;val entry=AoristContextContent.entries(AoristContextContent.parse(bytes())).single{AoristContextContent.text(it,"templateBg")==q.prompt.templateBg}
        val translation=AoristContextContent.text(entry,"translationRu")
        assertFalse(compose.onRoot(useUnmergedTree=true).printToString().contains(translation))
        compose.onNodeWithText(text(R.string.ap_answer)).performScrollTo().performTextInput("неверный черновик")
        back()
        awaitText(text(R.string.transfer_title))
        compose.onNodeWithText(text(R.string.home)).performClick()
        click(R.string.aorist_title)
        awaitText(text(R.string.aorist_search))
        click(R.string.aop_title)
        awaitText("неверный черновик")
        assertEquals(q.id,runBlocking{app.aoristPractice.restore()!!.question!!.id})
        click(R.string.typing_submit);awaitText(app.getString(R.string.aoc_translation,translation));click(R.string.ap_next);awaitText(text(R.string.aop_summary))
        assertEquals(1L,runBlocking{app.aoristStatistics.overview().exercises.getValue(AoristExercise.CONTEXT_TYPED).incorrect})
        assertTrue(fake.spoken.isEmpty())
    }
}
