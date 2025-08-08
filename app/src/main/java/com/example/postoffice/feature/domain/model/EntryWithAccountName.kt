package com.example.postoffice.feature.domain.model

data class EntryWithAccountName(
    val entryId : Int,
    val accountId : Int,
    val accountName : String,
    val date : String,
    val dailyAmount: Int,
    val currMonthTotalDeposit : Int,
    val instDeposited : Int,
    val instAmount : Int
)
