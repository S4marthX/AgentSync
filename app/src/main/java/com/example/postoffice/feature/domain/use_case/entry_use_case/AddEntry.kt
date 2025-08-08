package com.example.postoffice.feature.domain.use_case.entry_use_case

import com.example.postoffice.feature.domain.model.Entry
import com.example.postoffice.feature.domain.model.InvalidEntryException
import com.example.postoffice.feature.domain.repository.EntryRepository

class AddEntry(
    private val repository: EntryRepository
) {
    @Throws(InvalidEntryException :: class)
    suspend operator fun invoke(entry: Entry) : Long{
        if (entry.dailyAmount <= 0) {
            throw InvalidEntryException("Amount cannot be 0 or less than 0!")
        }
        return repository.insertEntry(entry)
    }
}