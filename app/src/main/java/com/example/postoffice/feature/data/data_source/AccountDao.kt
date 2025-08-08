package com.example.postoffice.feature.data.data_source

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import com.example.postoffice.feature.domain.model.Account
import com.example.postoffice.feature.domain.model.AccountWithEntries
import kotlinx.coroutines.flow.Flow

@Dao
interface AccountDao {

    @Insert // if same id note is present then it will replace
    suspend fun insertAccount(account: Account) : Long

    @Delete
    suspend fun deleteAccount(account: Account)

    @Query("SELECT * FROM Account WHERE name LIKE :query || '%'")
    fun searchAccount(query: String): Flow<List<Account>>

    @Query("SELECT * FROM Account")
    fun getAllAccounts() : Flow<List<Account>>

    @Query("SELECT * FROM Account WHERE id = :accountId")
    fun getAccountById(accountId : Int) : Flow<Account?>

    @Transaction
    @Query("SELECT * FROM Account WHERE id = :accountId")
    fun getAccountWithEntries(accountId: Int): Flow<AccountWithEntries?>
}