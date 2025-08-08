package com.example.postoffice.feature.domain.repository

import com.example.postoffice.feature.domain.model.Account
import com.example.postoffice.feature.domain.model.AccountWithEntries
import kotlinx.coroutines.flow.Flow

interface AccountRepository {

    suspend fun insertAccount(account: Account) : Long

    suspend fun deleteAccount(account: Account)

    fun getAllAccounts() : Flow<List<Account>>

    fun getAccountById(accountId : Int) : Flow<Account?>

    fun getAccountWithEntries(accountId : Int) : Flow<AccountWithEntries?>

    fun searchAccount(query : String) : Flow<List<Account>>

}