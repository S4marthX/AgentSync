package com.example.postoffice.feature.domain.use_case.entry_use_case

import com.example.postoffice.feature.domain.model.Account
import com.example.postoffice.feature.domain.model.EntryWithAccountName
import com.example.postoffice.feature.domain.repository.EntryRepository
import kotlinx.coroutines.flow.Flow

class GetAccountByEntryId(
    private val repository: EntryRepository
) {
    suspend operator fun invoke(id: Int): Account {
        return repository.getAccountByEntryId(id)
    }
}