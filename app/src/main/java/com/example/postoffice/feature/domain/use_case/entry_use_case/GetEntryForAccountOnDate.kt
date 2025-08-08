package com.example.postoffice.feature.domain.use_case.entry_use_case

import com.example.postoffice.feature.domain.model.Entry
import com.example.postoffice.feature.domain.repository.EntryRepository
import kotlinx.coroutines.flow.Flow

class GetEntryForAccountOnDate(
    private val repository: EntryRepository
) {
    suspend operator fun invoke(id : Int,date : String) : Entry?{
        return repository.getEntryForAccountOnDate(id,date)
    }
}