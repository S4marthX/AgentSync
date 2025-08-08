package com.example.postoffice.feature.presentation.view_account_screen

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.postoffice.feature.domain.model.AccountWithEntries
import com.example.postoffice.feature.domain.model.Entry
import com.example.postoffice.feature.domain.use_case.account_use_cases.AccountUseCases
import com.example.postoffice.feature.domain.use_case.entry_use_case.EntryUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.datetime.LocalDate
import javax.inject.Inject

@HiltViewModel
class ViewAccountViewModel @Inject constructor(
    private val accountUseCases: AccountUseCases,
    private val entryUseCases: EntryUseCases,
    savedStateHandle: SavedStateHandle // To get navigation arguments
) : ViewModel() {

    val months = listOf("All", "January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December")
    val years = listOf("All","2023","2024","2025","2026","2027","2028","2029","2030","2031","2032","2033","2034","2035","2036","2037")

    // Holds the state for the account details
    private val _account = MutableStateFlow<AccountWithEntries?>(null)
    val account = _account.asStateFlow()

    private val _lastEntry = MutableStateFlow<Entry?>(null)
    val entry = _lastEntry.asStateFlow()

    private val _selectedMonth = MutableStateFlow("All")
    val selectedMonth: StateFlow<String> = _selectedMonth

    private val _selectedYear = MutableStateFlow("All")
    val selectedYear: StateFlow<String> = _selectedYear

    init {
        // Retrieve the accountId passed via navigation
        val accountIdString: String? = savedStateHandle["accountId"]
        val accountId: Int? = accountIdString?.toIntOrNull()
        accountId?.let {id->
            viewModelScope.launch {
                // Fetch the specific account from your repository/DAO
                accountUseCases.getAccountWithEntries(id).collect {account->
                    account?.let {
                        _account.value = it
                        _lastEntry.value = entryUseCases.getLastEntryByAccountId(id)
                    }
                }
            }
        }
    }

    fun onMonthSelected(month: String) {
        _selectedMonth.value = month
    }

    fun onYearSelected(year: String) {
        _selectedYear.value = year
    }

    val filteredEntries: StateFlow<List<Entry>> = combine(
        selectedMonth,
        selectedYear
    ) { month, year ->
        val monthMap = months.mapIndexedNotNull { index, name -> if (index > 0) name to index else null }.toMap()
        account.value?.entries?.filter { entry ->
            val entryDate = LocalDate.parse(entry.date)
            val yearMatches = (year == "All" || entryDate.year.toString() == year)
            val monthMatches = (month == "All" || entryDate.monthNumber == monthMap[month])
            yearMatches && monthMatches
        } ?: emptyList()
    }.stateIn(
        CoroutineScope(Dispatchers.Main),
        SharingStarted.WhileSubscribed(5000),
        account.value?.entries ?: emptyList()
    )
}