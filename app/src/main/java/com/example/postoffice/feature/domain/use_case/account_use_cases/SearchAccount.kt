package com.example.postoffice.feature.domain.use_case.account_use_cases

import com.example.postoffice.feature.domain.model.Account
import com.example.postoffice.feature.domain.repository.AccountRepository
import kotlinx.coroutines.flow.Flow

class SearchAccount(
    private val repository: AccountRepository
) {
    operator fun invoke(query : String) : Flow<List<Account>>{
        return repository.searchAccount(query)
    }
}