package com.example.postoffice.di

import android.app.Application
import androidx.room.Room
import com.example.postoffice.feature.data.data_source.AppDatabase
import com.example.postoffice.feature.data.repository.AccountRepositoryImpl
import com.example.postoffice.feature.data.repository.EntryRepositoryImpl
import com.example.postoffice.feature.domain.repository.AccountRepository
import com.example.postoffice.feature.domain.repository.EntryRepository
import com.example.postoffice.feature.domain.use_case.account_use_cases.AccountUseCases
import com.example.postoffice.feature.domain.use_case.account_use_cases.AddAccount
import com.example.postoffice.feature.domain.use_case.account_use_cases.DeleteAccount
import com.example.postoffice.feature.domain.use_case.account_use_cases.GetAccount
import com.example.postoffice.feature.domain.use_case.account_use_cases.GetAccountWithEntries
import com.example.postoffice.feature.domain.use_case.account_use_cases.GetAccounts
import com.example.postoffice.feature.domain.use_case.account_use_cases.SearchAccount
import com.example.postoffice.feature.domain.use_case.entry_use_case.AddEntry
import com.example.postoffice.feature.domain.use_case.entry_use_case.DeleteEntries
import com.example.postoffice.feature.domain.use_case.entry_use_case.DeleteEntry
import com.example.postoffice.feature.domain.use_case.entry_use_case.EntryUseCases
import com.example.postoffice.feature.domain.use_case.entry_use_case.GetAccountByEntryId
import com.example.postoffice.feature.domain.use_case.entry_use_case.GetAllEntries
import com.example.postoffice.feature.domain.use_case.entry_use_case.GetAllEntriesByDate
import com.example.postoffice.feature.domain.use_case.entry_use_case.GetDatesByMonthYear
import com.example.postoffice.feature.domain.use_case.entry_use_case.GetEntriesWithAccountByDate
import com.example.postoffice.feature.domain.use_case.entry_use_case.GetEntriesWithAccountById
import com.example.postoffice.feature.domain.use_case.entry_use_case.GetEntryById
import com.example.postoffice.feature.domain.use_case.entry_use_case.GetEntryForAccountOnDate
import com.example.postoffice.feature.domain.use_case.entry_use_case.GetLastEntryByAccountId
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent :: class)
object AppModule {
    @Provides
    @Singleton
    fun provideAppDatabase(app : Application) : AppDatabase{
        return Room.databaseBuilder(
            app,
            AppDatabase::class.java,
            AppDatabase.DATABASE_NAME
        ).build()
    }

    @Provides
    @Singleton
    fun provideAccountRepository(db : AppDatabase) : AccountRepository{
        return AccountRepositoryImpl(db.accountDao)
    }

    @Provides
    @Singleton
    fun provideEntryRepository(db : AppDatabase) : EntryRepository{
        return EntryRepositoryImpl(db.entryDao)
    }

    @Provides
    @Singleton
    fun provideAccountUseCases(repository: AccountRepository) : AccountUseCases {
        return AccountUseCases(
            getAccount = GetAccount(repository),
            addAccount = AddAccount(repository),
            deleteAccount = DeleteAccount(repository),
            getAccountWithEntries = GetAccountWithEntries(repository),
            searchAccount = SearchAccount(repository),
            getAccounts = GetAccounts(repository)
        )
    }

    @Provides
    @Singleton
    fun provideEntryUseCases(repository: EntryRepository) : EntryUseCases {
        return EntryUseCases(
            addEntry = AddEntry(repository),
            deleteEntry = DeleteEntry(repository),
            getAllEntries = GetAllEntries(repository),
            getAllEntriesByDate = GetAllEntriesByDate(repository),
            getEntryById = GetEntryById(repository),
            getEntriesWithAccountById = GetEntriesWithAccountById(repository),
            getEntriesWithAccountByDate = GetEntriesWithAccountByDate(repository),
            deleteEntries = DeleteEntries(repository),
            getAccountByEntryId = GetAccountByEntryId(repository),
            getLastEntryByAccountId = GetLastEntryByAccountId(repository),
            getDatesByMonthYear = GetDatesByMonthYear(repository),
            getEntryForAccountOnDate = GetEntryForAccountOnDate(repository)
        )
    }
}

