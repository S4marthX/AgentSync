package com.example.postoffice.feature.domain.use_case.account_use_cases

import com.example.postoffice.feature.domain.model.Account
import com.example.postoffice.feature.domain.repository.AccountRepository
import kotlinx.coroutines.flow.Flow

class GetAccount(
    private val repository: AccountRepository
) {
    operator fun invoke(id : Int) : Flow<Account?> {
        return repository.getAccountById(id)
    }
}