package com.example.postoffice.feature.domain.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    foreignKeys = [ForeignKey(
        entity = Account::class,
        parentColumns = ["id"],
        childColumns = ["accountId"],
        onDelete = ForeignKey.CASCADE
    )],
    indices = [
        Index("accountId"),
        Index(value = ["accountId", "date"], unique = true)
    ]
)
data class Entry(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val accountId: Int,
    val date: String,
    val dailyAmount: Int,
    val currMonthTotalDeposit : Int = 0,
    val instDeposited : Int = 0
)

class InvalidEntryException(message : String) : Exception(message)
