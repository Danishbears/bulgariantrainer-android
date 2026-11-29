package com.danishbears.bulgariantrainer.ui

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

internal data class AoristContextImportUi(val busy:Boolean=false,val preview:AoristContextPreview?=null,
    val summary:AoristContextSummary?=null,val error:String?=null,val lost:Boolean=false)
internal class AoristContextImportViewModel(private val repository:AoristContextRepository,private val documents:AoristDocuments,
    private val saved:SavedStateHandle):ViewModel() {
    private val mutable=MutableStateFlow(AoristContextImportUi(lost=saved["contextPreview"]?:false));val state=mutable.asStateFlow()
    private fun action(block:suspend()->Unit){if(mutable.value.busy)return;mutable.update{it.copy(busy=true,error=null)}
        viewModelScope.launch{try{block()}catch(e:CancellationException){throw e}catch(e:Exception){mutable.update{it.copy(error=if(e is IllegalArgumentException)e.message else "Не удалось прочитать или сохранить упражнения. Повторите операцию.")}}
            finally{mutable.update{it.copy(busy=false)}}}}
    fun inspect(uri:Uri)=action {
        saved["contextPreview"]=false;mutable.update{it.copy(preview=null,summary=null,lost=false)}
        val(name,bytes)=documents.read(uri);val p=repository.preview(name,bytes);saved["contextPreview"]=true
        mutable.update{it.copy(preview=p)}
    }
    fun confirm()=action {
        val p=mutable.value.preview?:return@action;val result=repository.confirm(p)
        saved["contextPreview"]=false;mutable.update{it.copy(preview=null,summary=result)}
    }
}

@Composable internal fun AoristContextImportScreen(model:AoristContextImportViewModel,onBack:()->Unit) {
    val state by model.state.collectAsStateWithLifecycle();var confirm by rememberSaveable{mutableStateOf(false)}
    val open=rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()){uri->uri?.let(model::inspect)}
    BackHandler{if(!state.busy)onBack()}
    val p=state.preview;val valid=p?.canConfirm==true
    if(confirm&&valid)AlertDialog(onDismissRequest={confirm=false},title={Text(stringResource(R.string.aoc_confirm))},
        text={Text(stringResource(R.string.aoc_confirm_hint))},confirmButton={TextButton(enabled=!state.busy,onClick={confirm=false;model.confirm()}){Text(stringResource(R.string.aoc_save))}},
        dismissButton={TextButton(onClick={confirm=false}){Text(stringResource(R.string.cancel_edit))}})
    Scaffold(contentWindowInsets=WindowInsets(0,0,0,0),topBar={AspectTopBar(stringResource(R.string.aoc_import),onBack,enabled=!state.busy)}){padding->
        LazyColumn(Modifier.fillMaxSize().padding(padding),contentPadding=PaddingValues(20.dp),verticalArrangement=Arrangement.spacedBy(14.dp)) {
            item{Text(stringResource(R.string.aoc_import_hint));Button(enabled=!state.busy,onClick={open.launch(arrayOf("application/json","text/plain","application/octet-stream"))},modifier=Modifier.fillMaxWidth()){Text(stringResource(R.string.aoc_choose))}}
            if(state.busy)item{CircularProgressIndicator()}
            state.error?.let{item{AspectNotice(it,true)}}
            if(state.lost)item{AspectNotice(stringResource(R.string.aorist_preview_lost))}
            state.summary?.let{s->item{AspectNotice(stringResource(R.string.aoc_summary,s.added,s.unchanged,s.total))}}
            if(p!=null){
                item{Text(p.filename);p.error?.let{AspectNotice(it,true)}
                    Text(stringResource(R.string.aoc_preview,p.rows.count{it.kind==AoristContextKind.NEW},p.rows.count{it.kind==AoristContextKind.UNCHANGED},p.rows.count{it.kind==AoristContextKind.CONFLICT},p.rows.count{it.kind==AoristContextKind.INVALID}))
                    Button(enabled=valid&&!state.busy,onClick={confirm=true},modifier=Modifier.fillMaxWidth()){Text(stringResource(R.string.aoc_confirm))}}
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
