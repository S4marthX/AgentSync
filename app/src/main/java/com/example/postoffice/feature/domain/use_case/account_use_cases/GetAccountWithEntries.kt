package com.example.postoffice.feature.domain.use_case.account_use_cases

import com.example.postoffice.feature.domain.model.AccountWithEntries
import com.example.postoffice.feature.domain.repository.AccountRepository
import kotlinx.coroutines.flow.Flow

class GetAccountWithEntries(
    private val repository: AccountRepository
) {
    operator fun invoke(accountId : Int) : Flow<AccountWithEntries?> {
        return repository.getAccountWithEntries(accountId)
    }
}