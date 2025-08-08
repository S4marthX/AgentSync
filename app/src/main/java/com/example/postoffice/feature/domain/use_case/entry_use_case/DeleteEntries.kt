package com.example.postoffice.feature.domain.use_case.entry_use_case

import com.example.postoffice.feature.domain.repository.EntryRepository

class DeleteEntries(
    private val repository: EntryRepository
) {
    suspend operator fun invoke(ids : List<Int>){
        repository.deleteEntryByIds(ids)
    }
}