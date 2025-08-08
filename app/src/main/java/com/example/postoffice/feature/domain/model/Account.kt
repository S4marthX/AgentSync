package com.example.postoffice.feature.domain.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Account(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name : String,
    val instAmount : Int
)

class InvalidAccountException(message : String) : Exception(message)

