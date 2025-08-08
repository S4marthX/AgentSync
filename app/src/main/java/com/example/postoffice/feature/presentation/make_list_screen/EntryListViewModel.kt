package com.example.postoffice.feature.presentation.make_list_screen

import android.content.Context
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.core.content.FileProvider
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.postoffice.feature.domain.model.EntryWithAccountName
import com.example.postoffice.feature.domain.use_case.entry_use_case.EntryUseCases
import com.example.postoffice.feature.domain.util.PdfGenerator
import com.example.postoffice.feature.presentation.add_edit_entry_screen.UiEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.datetime.Clock
import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import javax.inject.Inject

@HiltViewModel
class EntryListViewModel @Inject constructor(
    private val entryUseCases: EntryUseCases
) : ViewModel(){

    private val _state = mutableStateOf(EntryListState())
    val state : State<EntryListState> = _state

    private val _uiEvent = MutableSharedFlow<UiEvent>()
    val uiEvent = _uiEvent.asSharedFlow()

    init {
        getTodayEntries()
    }

    fun enableSelectionMode() {
        _state.value = state.value.copy(
            isSelectionMode = true
        )
    }

    fun cancelSelection() {
        _state.value = state.value.copy(
            isSelectionMode = false,
            selectedIds = emptySet()
        )
    }

    fun onEvent(event : EntryListEvent){
        when(event){
            is EntryListEvent.ToggleSelection -> {
                if (state.value.selectedIds.contains(event.entryId)) {
                    _state.value = state.value.copy(
                        selectedIds = state.value.selectedIds - event.entryId
                    )
                } else {
                    _state.value = state.value.copy(
                        selectedIds = state.value.selectedIds + event.entryId
                    )
                }
            }

            is EntryListEvent.DeleteMultipleEntries -> {
                viewModelScope.launch {
                    entryUseCases.deleteEntries(event.eventIdList)
                    cancelSelection()
                }
            }
        }
    }

    fun getTodayDate(): String {
        // Get the current moment in time from the system clock.
        val now = Clock.System.now()

        // To determine a "date", you need a time zone.
        // We use the system's default time zone to get the user's local date.
        val zone = TimeZone.currentSystemDefault()

        // Convert the instant to a LocalDateTime and then get the date part.
        return now.toLocalDateTime(zone).date.toString()
    }

    private fun getTodayEntries() {
        viewModelScope.launch {
            val today = getTodayDate()
            entryUseCases.getEntriesWithAccountByDate(today)
                .collect { entries ->
                    // This block will now execute whenever the database provides new data.
                    _state.value = state.value.copy(
                        entries = entries
                    )
                }
        }
    }

    fun onExportToPdfClick(context: Context , accounts : List<EntryWithAccountName>) {
        viewModelScope.launch(Dispatchers.IO) { // Use IO dispatcher for file operations
            val date = getTodayDate()
            val pdfFile = PdfGenerator.generateAccountsPdf(context, accounts , date)
            pdfFile?.let { file ->
                val uri = FileProvider.getUriForFile(
                    context,
                    "${context.packageName}.provider", // Must match authority in manifest
                    file
                )
                // Emit event back to the UI thread
                viewModelScope.launch {
                    _uiEvent.emit(UiEvent.PdfGenerated(uri))
                }
            }
        }
    }
}