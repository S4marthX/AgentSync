package com.example.postoffice.feature.domain.repository

import com.example.postoffice.feature.domain.model.Account
import com.example.postoffice.feature.domain.model.Entry
import com.example.postoffice.feature.domain.model.EntryWithAccountName
import kotlinx.coroutines.flow.Flow

interface EntryRepository {

    suspend fun insertEntry(entry : Entry) : Long

    suspend fun deleteEntry(entry: Entry)

    suspend fun deleteEntryByIds(ids : List<Int>)

    fun getEntryById(entryId: Int) : Flow<Entry?>

    fun getEntriesWithAccountByDate(targetDate: String): Flow<List<EntryWithAccountName>>

    fun getEntriesWithAccountById(id : Int) : Flow<EntryWithAccountName?>

    fun observeAllEntries() : Flow<List<Entry>>

    fun observeAllEntriesByDate(date : String) : Flow<List<Entry>>

    suspend fun getAccountByEntryId(id : Int) : Account

    suspend fun getLastEntryByAccountId(id : Int) : Entry?

    fun getDatesByMonthYear(month : String,year : String) : Flow<List<String>>

    suspend fun getEntryForAccountOnDate(accountId: Int, date: String): Entry?
}

