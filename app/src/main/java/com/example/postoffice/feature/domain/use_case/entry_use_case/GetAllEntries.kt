package com.example.postoffice.feature.domain.use_case.entry_use_case

import com.example.postoffice.feature.domain.model.Entry
import com.example.postoffice.feature.domain.repository.EntryRepository
import kotlinx.coroutines.flow.Flow

class GetAllEntries(
    private val repository: EntryRepository
) {
    operator fun invoke() : Flow<List<Entry>>{
        return repository.observeAllEntries()
    }
}