package com.danishbears.bulgariantrainer.ui

import android.content.ActivityNotFoundException
import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.*
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.danishbears.bulgariantrainer.R
import com.danishbears.bulgariantrainer.aorist.*
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

internal data class AoristContextImportUi(
    val busy: Boolean = false,
    val preview: AoristContextPreview? = null,
    val summary: AoristContextSummary? = null,
    val error: String? = null,
    val failureMessage: Int? = null,
    val lost: Boolean = false,
)

internal class AoristContextImportViewModel(
    private val repository: AoristContextRepository,
    private val documents: AoristDocuments,
    private val saved: SavedStateHandle,
) : ViewModel() {
    private val mutable = MutableStateFlow(AoristContextImportUi(lost = saved["contextPreview"] ?: false))
    val state = mutable.asStateFlow()

    private fun action(failureMessage: Int, block: suspend () -> Unit) {
        if (mutable.value.busy) return
        mutable.update { it.copy(busy = true, error = null, failureMessage = null) }
        viewModelScope.launch {
            try {
                block()
            } catch (error: CancellationException) {
                throw error
            } catch (error: AoristException) {
                val message = error.message?.takeIf { it.isNotBlank() }
                mutable.update { it.copy(error = message, failureMessage = if (message == null) failureMessage else null) }
            } catch (_: Exception) {
                mutable.update { it.copy(failureMessage = failureMessage) }
            } finally {
                mutable.update { it.copy(busy = false) }
            }
        }
    }

    fun inspect(uri: Uri) = action(R.string.aoc_read_error) {
        saved["contextPreview"] = false
        mutable.update { it.copy(preview = null, summary = null, lost = false) }
        val (name, bytes) = documents.read(uri)
        val preview = repository.preview(name, bytes)
        saved["contextPreview"] = true
        mutable.update { it.copy(preview = preview) }
    }

    fun confirm() {
        val preview = mutable.value.preview?.takeIf { it.canConfirm } ?: return
        action(R.string.aoc_save_error) {
            val result = repository.confirm(preview)
            saved["contextPreview"] = false
            mutable.update { it.copy(preview = null, summary = result) }
        }
    }
}

@Composable
internal fun AoristContextImportScreen(
    model: AoristContextImportViewModel,
    onBack: () -> Unit,
    onPractice: () -> Unit,
) {
    val state by model.state.collectAsStateWithLifecycle()
    var confirm by rememberSaveable { mutableStateOf(false) }
    var pickerOpen by rememberSaveable { mutableStateOf(false) }
    var pickerMessage by rememberSaveable { mutableStateOf<Int?>(null) }
    val open = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        pickerOpen = false
        if (uri == null) pickerMessage = R.string.aoc_picker_cancelled else model.inspect(uri)
    }
    val canNavigate = !state.busy && !pickerOpen
    BackHandler { if (canNavigate) onBack() }
    val p = state.preview
    val valid = p?.canConfirm == true
    if(confirm&&valid&&canNavigate)AlertDialog(onDismissRequest={confirm=false},title={Text(stringResource(R.string.aoc_confirm))},
        text={Text(stringResource(R.string.aoc_confirm_hint))},confirmButton={TextButton(enabled=!state.busy,onClick={confirm=false;model.confirm()}){Text(stringResource(R.string.aoc_save))}},
        dismissButton={TextButton(onClick={confirm=false}){Text(stringResource(R.string.cancel_edit))}})
    Scaffold(contentWindowInsets=WindowInsets(0,0,0,0),topBar={AspectTopBar(stringResource(R.string.aoc_import),onBack,enabled=canNavigate)}){padding->
        LazyColumn(Modifier.fillMaxSize().padding(padding),contentPadding=PaddingValues(20.dp),verticalArrangement=Arrangement.spacedBy(14.dp)) {
            item {
                Text(stringResource(R.string.aoc_import_hint))
                Button(
                    enabled = canNavigate,
                    onClick = {
                        if (!pickerOpen && !model.state.value.busy) {
                            pickerOpen = true
                            pickerMessage = null
                            try {
                                open.launch(arrayOf("application/json", "text/plain", "application/octet-stream"))
                            } catch (_: ActivityNotFoundException) {
                                pickerOpen = false
                                pickerMessage = R.string.aoc_picker_unavailable
                            }
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                ) { Text(stringResource(R.string.aoc_choose)) }
            }
            if (state.busy) item { CircularProgressIndicator() }
            pickerMessage?.let { message ->
                item { AspectNotice(stringResource(message), error = message == R.string.aoc_picker_unavailable) }
            }
            state.failureMessage?.let { message -> item { AspectNotice(stringResource(message), error = true) } }
            state.error?.let { item { AspectNotice(it, error = true) } }
            if (state.lost) item { AspectNotice(stringResource(R.string.aorist_preview_lost)) }
            state.summary?.let { result ->
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        AspectNotice(stringResource(R.string.aoc_summary, result.added, result.unchanged, result.total))
                        Button(onClick = onPractice, enabled = canNavigate, modifier = Modifier.fillMaxWidth()) {
                            Text(stringResource(R.string.aoc_open_practice))
                        }
                    }
                }
            }
            if(p!=null){
                item{Text(p.filename);p.error?.let{AspectNotice(it,true)}
                    Text(stringResource(R.string.aoc_preview,p.rows.count{it.kind==AoristContextKind.NEW},p.rows.count{it.kind==AoristContextKind.UNCHANGED},p.rows.count{it.kind==AoristContextKind.CONFLICT},p.rows.count{it.kind==AoristContextKind.INVALID}))
                    Button(enabled=valid&&canNavigate,onClick={confirm=true},modifier=Modifier.fillMaxWidth()){Text(stringResource(R.string.aoc_confirm))}}
                items(p.rows.size){i->val row=p.rows[i]
                    Card(Modifier.fillMaxWidth()){Column(Modifier.padding(12.dp),verticalArrangement=Arrangement.spacedBy(8.dp)){
                        Text(stringResource(R.string.aoc_row, i + 1))
                        val person = if (row.person in AoristContent.persons) aoristFieldLabel(row.person) else row.person
                        val identity = listOf(row.id, row.verbId, person).filter { it.isNotBlank() }
                        if (identity.isNotEmpty()) Text(identity.joinToString(" · "))
                        if (row.template.isNotBlank()) Text(row.template)
                        Text(stringResource(when(row.kind){AoristContextKind.NEW->R.string.aorist_new;AoristContextKind.UNCHANGED->R.string.aorist_unchanged;AoristContextKind.CONFLICT->R.string.aoc_conflict
                            AoristContextKind.INVALID->R.string.aoc_invalid}))
                        row.issue?.let { Text(it, color = MaterialTheme.colorScheme.error) }
                    }}
                }
            }
        }
    }
}
