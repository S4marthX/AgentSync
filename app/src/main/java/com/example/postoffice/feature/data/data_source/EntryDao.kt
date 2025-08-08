package com.example.postoffice.feature.data.data_source

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.example.postoffice.feature.domain.model.Account
import com.example.postoffice.feature.domain.model.Entry
import com.example.postoffice.feature.domain.model.EntryWithAccountName
import kotlinx.coroutines.flow.Flow

@Dao
interface EntryDao {
    @Insert
    suspend fun insertEntry(entry: Entry) : Long

    @Delete
    suspend fun deleteEntry(entry: Entry)

    @Query("SELECT * FROM Entry WHERE id = :entryId")
    fun getEntryById(entryId: Int) : Flow<Entry?>

    @Query("DELETE FROM Entry WHERE id IN (:ids)")
    suspend fun deleteEntriesByIds(ids: List<Int>)

    @Query("""
        SELECT Entry.id AS entryId, Account.name AS accountName,
               Entry.date AS date, Entry.dailyAmount AS dailyAmount,
               Entry.currMonthTotalDeposit AS currMonthTotalDeposit,
               Entry.instDeposited AS instDeposited,
               Account.instAmount AS instAmount,
               Account.id AS accountId
        FROM Entry
        INNER JOIN Account ON Entry.accountId = Account.id
        WHERE Entry.date = :targetDate
        ORDER BY Account.name ASC
    """)
    fun getEntriesWithAccountByDate(targetDate: String): Flow<List<EntryWithAccountName>>


    @Query("""
    SELECT Entry.id AS entryId, Account.name AS accountName,
               Entry.date AS date, Entry.dailyAmount AS dailyAmount,
               Entry.currMonthTotalDeposit AS currMonthTotalDeposit,
               Entry.instDeposited AS instDeposited,
               Account.instAmount AS instAmount,
               Account.id AS accountId
    FROM Entry
    INNER JOIN Account ON Entry.accountId = Account.id
    WHERE Entry.id = :entryId
    LIMIT 1
""")
    fun getEntryWithAccountById(entryId: Int): Flow<EntryWithAccountName?>

    @Query("""
    SELECT Account.*
    FROM Account
    INNER JOIN Entry ON Entry.accountId = Account.id
    WHERE Entry.id = :entryId
""")
    suspend fun getAccountByEntryId(entryId: Int): Account

    @Query("""
    SELECT * FROM Entry 
    WHERE accountId = :accountId 
    ORDER BY date DESC, id DESC 
    LIMIT 1
""")
    suspend fun getLastEntryForAccount(accountId: Int): Entry?

    @Query("""
    SELECT DISTINCT date 
    FROM Entry 
    WHERE strftime('%m', date) = :month 
      AND strftime('%Y', date) = :year 
    ORDER BY date DESC
""")
    fun getDatesByMonthYear(month: String, year: String): Flow<List<String>>

    //for history section
    @Query("SELECT * FROM Entry ORDER BY date DESC")
    fun observeAllEntries(): Flow<List<Entry>>

    @Query("SELECT * FROM Entry WHERE Entry.date = :targetDate")
    fun observeAllEntriesByDate(targetDate : String): Flow<List<Entry>>

    @Query("SELECT * FROM Entry WHERE accountId = :accountId AND date = :date LIMIT 1")
    suspend fun getEntryForAccountOnDate(accountId: Int, date: String): Entry?
}
