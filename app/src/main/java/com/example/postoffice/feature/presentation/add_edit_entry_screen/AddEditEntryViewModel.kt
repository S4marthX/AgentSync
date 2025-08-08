package com.example.postoffice.feature.presentation.add_edit_entry_screen

import android.net.Uri
import androidx.compose.runtime.IntState
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.postoffice.feature.domain.model.Account
import com.example.postoffice.feature.domain.model.Entry
import com.example.postoffice.feature.domain.use_case.account_use_cases.AccountUseCases
import com.example.postoffice.feature.domain.use_case.entry_use_case.EntryUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.datetime.Clock
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import javax.inject.Inject
import kotlin.collections.emptyList

@HiltViewModel
class AddEditEntryViewModel @Inject constructor(
    private val entryUseCases: EntryUseCases,
    private val accountUseCases : AccountUseCases,
    private val savedStateHandle: SavedStateHandle
) : ViewModel(){

    val entryIdString : String? = savedStateHandle["entryId"]
    val entryId: Int? = entryIdString?.toIntOrNull()

    // State for the amount input field
    private val _amountInput = MutableStateFlow("")
    val amountInput = _amountInput.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    private val _uiEvent = MutableSharedFlow<UiEvent>()
    val uiEvent = _uiEvent.asSharedFlow()

    var selectedAccount = mutableStateOf<Account?>(null)
        private set

    // Holds the search results
    @OptIn(ExperimentalCoroutinesApi::class, FlowPreview::class)
    val searchResults : StateFlow<List<Account>> = _searchQuery
        .debounce(300) // Avoid querying on every keystroke
        .flatMapLatest { query ->
            if (query.isBlank()) {
                flowOf(emptyList()) // Return empty list if query is blank
            } else {
                accountUseCases.searchAccount(query)
            }
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val isSaveEnabled: StateFlow<Boolean> =
        combine(searchQuery, amountInput) { name, amountStr ->
            val isNameValid = name.isNotBlank()
            val amount = amountStr.toLongOrNull() // Using toLongOrNull is slightly more efficient
            val isAmountValid = amount != null && amount > 0
            isNameValid && isAmountValid
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = false
        )

init {
    entryId?.let { id ->
        if (id != 0) { // Only fetch if it's a real ID
            viewModelScope.launch {
                entryUseCases.getEntryById(id).collect { entry ->
                    entry?.let { en ->
                        // Update the state only if the fields aren't already populated by the user
                        // This check prevents overwriting user input if they are quick
                        if (amountInput.value.isEmpty()){
                            _amountInput.value = en.dailyAmount.toLong().toString()
                        }
                        accountUseCases.getAccount(en.accountId).collect {account->
                            account?.let {
                                onAccountSelected(it)
                                if (searchQuery.value.isEmpty()) {
                                    _searchQuery.value = it.name
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

    // ✨ NEW: State to determine if an error should be shown
    val showError: StateFlow<Boolean> = combine(searchQuery, searchResults) { query, results  ->
        query.isNotBlank() && results.isEmpty()
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = false
    )

    //public functions for ui
    fun onNameChange(name: String) {
        _searchQuery.value = name
    }

    fun onAmountChange(amount: String) {
        // Allow only  whole numbers
        if (amount.matches(Regex("^\\d*\$"))) {
            _amountInput.value = amount
        }
    }

    fun onSaveClick() {
        viewModelScope.launch {

            val account = selectedAccount.value
            val amount = amountInput.value.toIntOrNull()
            val today = Clock.System.now()
                .toLocalDateTime(TimeZone.currentSystemDefault())
                .date
                .toString()
            var lastEntry : Entry?
            if (account == null){
                _uiEvent.emit(UiEvent.ShowError("Please enter a valid account."))
                return@launch
            }
            else{
                lastEntry = entryUseCases.getLastEntryByAccountId(account.id)
            }
            val existing = entryUseCases.getEntryForAccountOnDate(account.id,today)
            if (amount == null || amount <= 0) {
                _uiEvent.emit(UiEvent.ShowError("Please enter a valid amount."))
                return@launch
            }
            val entryToSave = Entry(
                id = entryId ?: 0,
                accountId = account.id,
                date = today,
                dailyAmount = amount,
                currMonthTotalDeposit = calculations(lastEntry,amount,account.instAmount).first,
                instDeposited = calculations(lastEntry,amount,account.instAmount).second
            )
            if (existing == null){
                entryUseCases.addEntry(entryToSave)
                _uiEvent.emit(UiEvent.SaveSuccess)
            }else{
                _uiEvent.emit(UiEvent.ShowError(
                    message = "An entry for this account already exists on this date.Delete it first !"
                ))
            }

        }
    }

    fun onAccountSelected(account: Account?) {
        selectedAccount.value = account
    }

    private fun calculations(
        entry : Entry?,
        amount : Int,
        inst : Int
    ) : Pair<Int, Int>{
        var x : Int = 0
        var y : Int = 0
        if(entry != null){
            x = entry.currMonthTotalDeposit
            y = entry.instDeposited
        }
        val temp = x
        x = ((x+amount)%inst)
        y += (temp+amount)/inst
        return Pair(x,y)
    }
}

sealed class UiEvent {
    data object SaveSuccess : UiEvent()
    data class ShowError(val message: String) : UiEvent()
    data class PdfGenerated(val uri: Uri) : UiEvent()
}