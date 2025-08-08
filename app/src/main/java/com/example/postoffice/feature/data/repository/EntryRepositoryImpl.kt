package com.example.postoffice.feature.data.repository

import com.example.postoffice.feature.data.data_source.EntryDao
import com.example.postoffice.feature.domain.model.Account
import com.example.postoffice.feature.domain.model.Entry
import com.example.postoffice.feature.domain.model.EntryWithAccountName
import com.example.postoffice.feature.domain.repository.EntryRepository
import kotlinx.coroutines.flow.Flow

class EntryRepositoryImpl(
    private val dao: EntryDao
) : EntryRepository {
    override suspend fun insertEntry(entry: Entry): Long {
        return dao.insertEntry(entry)
    }

    override suspend fun deleteEntry(entry: Entry) {
        return dao.deleteEntry(entry)
    }

    override suspend fun deleteEntryByIds(ids: List<Int>) {
        return dao.deleteEntriesByIds(ids)
    }

    override fun getEntryById(entryId: Int): Flow<Entry?> {
        return dao.getEntryById(entryId)
    }

    override fun getEntriesWithAccountByDate(targetDate: String): Flow<List<EntryWithAccountName>> {
        return dao.getEntriesWithAccountByDate(targetDate)
    }

    override fun getEntriesWithAccountById(id: Int): Flow<EntryWithAccountName?> {
        return dao.getEntryWithAccountById(id)
    }

    override fun observeAllEntries(): Flow<List<Entry>> {
        return dao.observeAllEntries()
    }

    override fun observeAllEntriesByDate(date: String): Flow<List<Entry>> {
        return dao.observeAllEntriesByDate(date)
    }

    override suspend fun getAccountByEntryId(id: Int): Account {
        return dao.getAccountByEntryId(id)
    }

    override suspend fun getLastEntryByAccountId(id: Int): Entry? {
        return dao.getLastEntryForAccount(id)
    }

    override fun getDatesByMonthYear(
        month: String,
        year: String
    ): Flow<List<String>> {
        return dao.getDatesByMonthYear(month,year)
    }

    override suspend fun getEntryForAccountOnDate(accountId: Int, date: String): Entry? {
        return dao.getEntryForAccountOnDate(accountId, date)
    }
}

