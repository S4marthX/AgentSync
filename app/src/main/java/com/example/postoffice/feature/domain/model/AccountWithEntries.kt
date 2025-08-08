package com.example.postoffice.feature.domain.model

import androidx.room.Embedded
import androidx.room.Relation

data class AccountWithEntries(
    @Embedded val account: Account,
    @Relation(
        parentColumn = "id",
        entityColumn = "accountId"
    )
    val entries : List<Entry>
)
