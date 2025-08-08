package com.example.postoffice.feature.domain.use_case.account_use_cases

data class AccountUseCases(
    val getAccount: GetAccount,
    val getAccounts: GetAccounts,
    val deleteAccount: DeleteAccount,
    val addAccount: AddAccount,
    val searchAccount: SearchAccount,
    val getAccountWithEntries: GetAccountWithEntries
)
