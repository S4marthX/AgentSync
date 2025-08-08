package com.example.postoffice.feature.presentation.add_edit_account_screen

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.postoffice.feature.domain.model.Account
import com.example.postoffice.feature.domain.use_case.account_use_cases.AccountUseCases
import com.example.postoffice.feature.presentation.add_edit_entry_screen.UiEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddEditAccountViewModel @Inject constructor(
    private val accountUseCases: AccountUseCases,
    private val savedStateHandle: SavedStateHandle
) : ViewModel(){
    private val accountId: Int? = savedStateHandle["accountId"]

    // State for the amount input field
    private val _amountInput = MutableStateFlow("")
    val amountInput = _amountInput.asStateFlow()

    private val _nameInput = MutableStateFlow("")
    val nameInput = _nameInput.asStateFlow()

    private val _uiEvent = MutableSharedFlow<UiEvent>()
    val uiEvent = _uiEvent.asSharedFlow()

    val isSaveEnabled: StateFlow<Boolean> =
        combine(nameInput, amountInput) { name, amountStr ->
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
        accountId?.let { id ->
            if (id != 0) {
                viewModelScope.launch {
                    accountUseCases.getAccount(id).collect { account ->
                        account?.let {
                            if (amountInput.value.isEmpty() && nameInput.value.isEmpty()) {
                                _amountInput.value = it.instAmount.toLong().toString()
                                _nameInput.value = it.name
                            }
                        }
                    }
                }

            }
        }
    }

    fun onNameChange(name: String) {
        _nameInput.value = name
    }

    fun onAmountChange(amount: String) {
        // Allow only  whole numbers
        if (amount.matches(Regex("^\\d*\$"))) {
            _amountInput.value = amount
        }
    }

    fun onSaveClick(){
        viewModelScope.launch {
            val name = nameInput.value
            val amount = amountInput.value.toIntOrNull()

            if (amount == null || amount <= 0) {
                _uiEvent.emit(UiEvent.ShowError("Please enter a valid amount."))
                return@launch
            }

            val accountToSave = Account(
                id = accountId ?: 0,
                name = name,
                instAmount = amount
            )
            accountUseCases.addAccount(accountToSave)
            _uiEvent.emit(UiEvent.SaveSuccess) // Signal success to the UI
        }
    }
}