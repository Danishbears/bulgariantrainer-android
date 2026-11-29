package com.danishbears.bulgariantrainer.ui

import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Edit
import com.danishbears.bulgariantrainer.typing.TypingRepository
import com.danishbears.bulgariantrainer.flashcards.FlashcardRepository
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.platform.LocalContext
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import com.danishbears.bulgariantrainer.sentences.SentenceRepository
import com.danishbears.bulgariantrainer.sentences.SentencePracticeRepository
import com.danishbears.bulgariantrainer.statistics.StatisticsRepository
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.danishbears.bulgariantrainer.R
import com.danishbears.bulgariantrainer.data.VocabularyRepository
import com.danishbears.bulgariantrainer.transfer.ContentTransferRepository
import com.danishbears.bulgariantrainer.transfer.DocumentGateway

private const val AoristPracticeRoute = "aorist-practice?context={context}"

@Composable
fun TrainerApp(repository: VocabularyRepository, transfer: ContentTransferRepository, flashcards: FlashcardRepository, typing: TypingRepository, sentences: SentenceRepository, sentencePractice: SentencePracticeRepository, statistics: StatisticsRepository) {
    val application = LocalContext.current.applicationContext as com.danishbears.bulgariantrainer.BulgarianTrainerApplication
    val backupModel: BackupViewModel = viewModel(factory = viewModelFactory { initializer { BackupViewModel(application.backup, com.danishbears.bulgariantrainer.backup.BackupDocuments(application)) } })
    val backupState by backupModel.state.collectAsStateWithLifecycle()
    val controller = rememberNavController()
    val model: VocabularyViewModel = viewModel(factory = viewModelFactory {
        initializer { VocabularyViewModel(repository, createSavedStateHandle()) }
    })
    val current by controller.currentBackStackEntryAsState()
    val route = current?.destination?.route ?: "home"
    PronunciationBoundary(route)
    val snackbar = remember { SnackbarHostState() }
    val notice by model.notice.collectAsStateWithLifecycle()
    val message = notice?.let { stringResource(when (it.kind) {
        NoticeKind.ARCHIVED -> R.string.word_archived
        NoticeKind.RESTORED -> R.string.word_restored
        NoticeKind.ARCHIVE_FAILED -> R.string.archive_error
    }) }
    LaunchedEffect(notice?.id) {
        val event = notice
        if (event != null && message != null) {
            snackbar.showSnackbar(message, withDismissAction = true)
            model.clearNotice(event.id)
        }
    }
    Scaffold(
        snackbarHost = { SnackbarHost(snackbar) },
        bottomBar = {
            if (!route.startsWith("word/") && !route.startsWith("sentence/") && !route.startsWith("aspect") && !route.startsWith("aorist")) NavigationBar {
                listOf("home" to R.string.home, "vocabulary" to R.string.dictionary, "flashcards" to R.string.flashcards, "typing" to R.string.typing, "transfer" to R.string.transfer).forEach { (target, label) ->
                    NavigationBarItem(enabled = !backupState.busy && !backupState.restored, selected = route == target,
                        onClick = { controller.navigate(target) {
                            popUpTo(controller.graph.findStartDestination().id) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        } },
                        icon = { Icon(when (target) { "home" -> Icons.Default.Home; "vocabulary" -> Icons.AutoMirrored.Filled.List; "flashcards" -> Icons.Default.Star; "typing" -> Icons.Default.Edit; else -> Icons.Default.Settings }, contentDescription = null) },
                        label = { Text(stringResource(label)) })
                }
            }
        },
    ) { padding ->
        NavHost(controller, startDestination = "home",
            modifier = Modifier.padding(padding).consumeWindowInsets(padding)) {
            composable("home") {
                val state by model.dashboard.collectAsStateWithLifecycle()
                DashboardScreen(state, model::retryDashboard,
                    onDictionary = { controller.navigate("vocabulary") { launchSingleTop = true } },
                    onAdd = { controller.navigate("word/new") },
                    onSentences = { controller.navigate("sentences") { launchSingleTop = true } },
                    onStatistics = { controller.navigate("statistics") { launchSingleTop = true } },
                    onBackup = { controller.navigate("backup") { launchSingleTop = true } },
                    onAspects = { controller.navigate("aspects") { launchSingleTop = true } },
                    onAorist = { controller.navigate("aorist") { launchSingleTop = true } })
            }
            composable("vocabulary") {
                VocabularyScreen(model, onAdd = { controller.navigate("word/new") },
                    onEdit = { controller.navigate("word/$it") })
            }
            composable("flashcards") {
                val model: FlashcardViewModel = viewModel(factory = viewModelFactory {
                    initializer { FlashcardViewModel(flashcards, createSavedStateHandle(), application.preferences) }
                })
                FlashcardScreen(model, onDictionary = { controller.navigate("vocabulary") { launchSingleTop = true } })
            }
            composable("typing") {
                val model: TypingViewModel = viewModel(factory = viewModelFactory {
                    initializer { TypingViewModel(typing, createSavedStateHandle(), application.preferences) }
                })
                TypingScreen(model, onDictionary = { controller.navigate("vocabulary") { launchSingleTop = true } })
            }
            composable("sentences") {
                val model: SentenceListViewModel = viewModel(factory = viewModelFactory {
                    initializer { SentenceListViewModel(sentences, createSavedStateHandle()) }
                })
                SentenceListScreen(model, onAdd = { controller.navigate("sentence/new") },
                    onEdit = { controller.navigate("sentence/$it") }, onTrain = { controller.navigate("sentence-practice") { launchSingleTop = true } })
            }
            composable("sentence-practice") {
                val model: SentencePracticeViewModel = viewModel(factory = viewModelFactory {
                    initializer { SentencePracticeViewModel(sentencePractice, createSavedStateHandle(), application.preferences) }
                })
                SentencePracticeScreen(model, onCollection = { controller.navigate("sentences") { launchSingleTop = true } })
            }
            composable("sentence/{sentenceId}", arguments = listOf(navArgument("sentenceId") { type = NavType.StringType })) {
                val model: SentenceEditorViewModel = viewModel(factory = viewModelFactory {
                    initializer { SentenceEditorViewModel(sentences, createSavedStateHandle()) }
                })
                SentenceEditorScreen(model, onClose = { controller.popBackStack() })
            }
            composable("statistics") {
                val model: StatisticsViewModel = viewModel(factory = viewModelFactory { initializer { StatisticsViewModel(statistics) } })
                StatisticsScreen(model, onWord = { controller.navigate("statistics-word/$it") })
            }
            composable("statistics-word/{wordId}", arguments = listOf(navArgument("wordId") { type = NavType.LongType })) { entry ->
                val model: WordMistakesViewModel = viewModel(factory = viewModelFactory {
                    initializer { WordMistakesViewModel(statistics, requireNotNull(entry.arguments).getLong("wordId")) }
                })
                WordMistakesScreen(model, onBack = { controller.popBackStack() })
            }
            composable(AoristPracticeRoute, arguments = listOf(navArgument("context") {
                type = NavType.BoolType
                defaultValue = false
            })) { entry ->
                val openInContext = entry.arguments?.getBoolean("context") == true
                val practiceModel: AoristPracticeViewModel = viewModel(factory = viewModelFactory {
                    initializer { AoristPracticeViewModel(application.aoristPractice, createSavedStateHandle(), openInContext) }
                })
                AoristPracticeScreen(practiceModel, onCollection = {
                    if (openInContext) {
                        controller.popBackStack()
                    } else if (!controller.popBackStack("aorist", false, saveState = true)) {
                        controller.navigate("aorist") { popUpTo("home"); launchSingleTop = true }
                    }
                }, onHelp = { controller.navigate("aorist-help") { launchSingleTop = true } },
                    onStatistics = { controller.navigate("aorist-statistics") { launchSingleTop = true } },
                    onContextImport = { controller.navigate("aorist-context-import") { launchSingleTop = true } })
            }
            composable("aorist") {
                val aoristModel:AoristViewModel=viewModel(factory=viewModelFactory {initializer {AoristViewModel(application.aorist,com.danishbears.bulgariantrainer.aorist.AoristDocuments(application),createSavedStateHandle())}})
                AoristScreen(aoristModel,onBack={controller.popBackStack()},onPractice={controller.navigate("aorist-practice"){launchSingleTop=true;restoreState=true}},
                    onHelp={controller.navigate("aorist-help"){launchSingleTop=true}},
                    onStatistics={controller.navigate("aorist-statistics"){launchSingleTop=true}},
                    onContextImport={controller.navigate("aorist-context-import"){launchSingleTop=true}})
            }
            composable("aorist-context-import") {
                val model:AoristContextImportViewModel=viewModel(factory=viewModelFactory {initializer {AoristContextImportViewModel(application.aoristContext,com.danishbears.bulgariantrainer.aorist.AoristDocuments(application),createSavedStateHandle())}})
                AoristContextImportScreen(model, onBack = { controller.popBackStack() }, onPractice = {
                    if (controller.currentDestination?.route == "aorist-context-import") {
                        val returnToPractice = controller.previousBackStackEntry?.destination?.route == AoristPracticeRoute
                        controller.popBackStack()
                        if (!returnToPractice) controller.navigate("aorist-practice?context=true") { launchSingleTop = true }
                    }
                })
            }
            composable("aorist-statistics") {
                val model:AoristStatisticsViewModel=viewModel(factory=viewModelFactory {initializer {AoristStatisticsViewModel(application.aoristStatistics,createSavedStateHandle())}})
                AoristStatisticsScreen(model,onBack={controller.popBackStack()})
            }
            composable("aorist-help") { AoristHelpScreen(onBack={controller.popBackStack()}) }
            composable("aspects") {
                val aspectModel: AspectViewModel = viewModel(factory = viewModelFactory {
                    initializer { AspectViewModel(application.aspects, com.danishbears.bulgariantrainer.aspect.AspectDocuments(application), createSavedStateHandle()) }
                })
                AspectScreen(aspectModel,onPractice={controller.navigate("aspect-practice"){launchSingleTop=true;restoreState=true}},
                    onBack={controller.popBackStack()},onHelp={controller.navigate("aspect-help"){launchSingleTop=true}},
                    onStatistics={controller.navigate("aspect-statistics"){launchSingleTop=true}})
            }
            composable("aspect-practice") {
                val model:AspectPracticeViewModel=viewModel(factory=viewModelFactory {initializer {AspectPracticeViewModel(application.aspectPractice,createSavedStateHandle())}})
                AspectPracticeScreen(model,onCollection={
                    if(!controller.popBackStack("aspects",false,saveState=true))controller.navigate("aspects"){popUpTo("home");launchSingleTop=true}
                },onHelp={controller.navigate("aspect-help"){launchSingleTop=true}})
            }
            composable("aspect-help") { AspectHelpScreen(onBack={controller.popBackStack()}) }
            composable("aspect-statistics") {
                val model:AspectStatisticsViewModel=viewModel(factory=viewModelFactory {initializer{AspectStatisticsViewModel(application.aspectStatistics,createSavedStateHandle())}})
                AspectStatisticsScreen(model,onBack={controller.popBackStack()})
            }
            composable("backup") { BackupScreen(backupModel) }
            composable("transfer") {
                val context = LocalContext.current.applicationContext
                val model: TransferViewModel = viewModel(factory = viewModelFactory {
                    initializer { TransferViewModel(transfer, DocumentGateway(context), createSavedStateHandle()) }
                })
                TransferScreen(model, onContextImport = {
                    controller.navigate("aorist-context-import") { launchSingleTop = true }
                })
            }
            composable("word/{wordId}", arguments = listOf(navArgument("wordId") { type = NavType.StringType })) {
                val editor: WordEditorViewModel = viewModel(factory = viewModelFactory {
                    initializer { WordEditorViewModel(repository, createSavedStateHandle()) }
                })
                WordEditorScreen(editor, onClose = { controller.popBackStack() })
            }
        }
    }
}
