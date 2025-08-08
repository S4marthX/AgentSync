package com.example.postoffice.feature.data.repository

import com.example.postoffice.feature.data.data_source.AccountDao
import com.example.postoffice.feature.domain.model.Account
import com.example.postoffice.feature.domain.model.AccountWithEntries
import com.example.postoffice.feature.domain.repository.AccountRepository
import kotlinx.coroutines.flow.Flow

class AccountRepositoryImpl(
    private val dao : AccountDao
) : AccountRepository{
    override suspend fun insertAccount(account: Account): Long {
        return dao.insertAccount(account)
    }

    override suspend fun deleteAccount(account: Account) {
        return dao.deleteAccount(account)
    }

    override fun getAllAccounts(): Flow<List<Account>> {
        return dao.getAllAccounts()
    }

    override fun getAccountById(accountId: Int): Flow<Account?> {
        return dao.getAccountById(accountId)
    }

    override fun getAccountWithEntries(accountId: Int): Flow<AccountWithEntries?> {
        return dao.getAccountWithEntries(accountId)
    }

    override fun searchAccount(query: String): Flow<List<Account>> {
        return dao.searchAccount(query)
    }
}