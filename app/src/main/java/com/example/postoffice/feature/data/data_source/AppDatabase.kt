package com.example.postoffice.feature.data.data_source

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.postoffice.feature.domain.model.Account
import com.example.postoffice.feature.domain.model.Entry


@Database(
    entities = [Account::class , Entry::class],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract val accountDao : AccountDao
    abstract val entryDao : EntryDao

    companion object {
        const val DATABASE_NAME = "app_db"
    }
}

