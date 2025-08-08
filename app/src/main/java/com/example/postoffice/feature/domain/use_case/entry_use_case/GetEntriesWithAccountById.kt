package com.example.postoffice.feature.domain.use_case.entry_use_case

import com.example.postoffice.feature.domain.model.EntryWithAccountName
import com.example.postoffice.feature.domain.repository.EntryRepository
import kotlinx.coroutines.flow.Flow

class GetEntriesWithAccountById(
    private val repository: EntryRepository
) {
    operator fun invoke(id : Int) : Flow<EntryWithAccountName?>{
        return repository.getEntriesWithAccountById(id)
    }
}