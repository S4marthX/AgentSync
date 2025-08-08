package com.example.postoffice.feature.presentation.manage_account_screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.postoffice.feature.domain.model.Account
import com.example.postoffice.feature.domain.use_case.account_use_cases.AccountUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AccountListViewModel @Inject constructor(
    private val accountUseCases: AccountUseCases
) : ViewModel() {

    // Holds the current text from the search bar
    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()


    @OptIn(ExperimentalCoroutinesApi::class, FlowPreview::class)
    val displayedAccounts: StateFlow<List<Account>> = _searchQuery
        .debounce(300) // Prevents querying on every single keystroke
        .flatMapLatest { query ->
            if (query.isBlank()) {
                accountUseCases.getAccounts()
            } else {
                accountUseCases.searchAccount(query)
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000), // Keeps the flow active for 5s after the UI is gone
            initialValue = emptyList() // Initial state is an empty list
        )

    fun deleteAccount(account: Account){
        viewModelScope.launch {
            accountUseCases.deleteAccount(account)
        }
    }

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }
}