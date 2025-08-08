package com.example.postoffice.feature.domain.use_case.account_use_cases

import com.example.postoffice.feature.domain.model.Account
import com.example.postoffice.feature.domain.repository.AccountRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class GetAccounts(
    private val repository: AccountRepository
) {
    operator fun invoke() : Flow<List<Account>>{
        return repository.getAllAccounts().map {
            it.sortedBy { it.name.lowercase() }
        }
    }
}