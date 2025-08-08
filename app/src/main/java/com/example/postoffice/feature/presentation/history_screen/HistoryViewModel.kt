package com.example.postoffice.feature.presentation.history_screen

import android.content.Context
import androidx.core.content.FileProvider
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.postoffice.feature.domain.model.EntryWithAccountName
import com.example.postoffice.feature.domain.use_case.entry_use_case.EntryUseCases
import com.example.postoffice.feature.domain.util.PdfGenerator
import com.example.postoffice.feature.presentation.add_edit_entry_screen.UiEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HistoryViewModel @Inject constructor(
    private val entryUseCases: EntryUseCases
) : ViewModel() {

    private val _filterMonth = MutableStateFlow<String>("") // e.g. "07"
    private val _filterYear = MutableStateFlow<String>("")  // e.g. "2025"
    private val _selectedDate = MutableStateFlow<String?>(null)

    @OptIn(ExperimentalCoroutinesApi::class)
    val filteredDates: StateFlow<List<String>> = combine(_filterMonth, _filterYear) { m, y ->
        m to y
    }.flatMapLatest { (month, year) ->
        if (month.isNotEmpty() && year.isNotEmpty())
            entryUseCases.getDatesByMonthYear(month, year)
        else flowOf(emptyList())
    }.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    @OptIn(ExperimentalCoroutinesApi::class)
    val EntriesForDate = _selectedDate.filterNotNull()
        .flatMapLatest { entryUseCases.getEntriesWithAccountByDate(it) }
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun setMonthYear(month: String, year: String) {
        _filterMonth.value = month
        _filterYear.value = year
    }

    fun onDateSelected(date: String) {
        _selectedDate.value = date
    }

    private val _uiEvent = MutableSharedFlow<UiEvent>()
    val uiEvent = _uiEvent.asSharedFlow()

    fun onExportToPdfClick(context: Context , accounts : List<EntryWithAccountName>) {
        viewModelScope.launch(Dispatchers.IO) { // Use IO dispatcher for file operations
            val date = _selectedDate.value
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

