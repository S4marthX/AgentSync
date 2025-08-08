package com.example.postoffice.feature.domain.use_case.entry_use_case

import com.example.postoffice.feature.domain.model.Entry
import com.example.postoffice.feature.domain.repository.EntryRepository

class GetLastEntryByAccountId(
    private val repository: EntryRepository
) {
    suspend operator fun invoke(id: Int): Entry? {
        return repository.getLastEntryByAccountId(id)
    }
}