package com.example.postoffice.feature.domain.use_case.account_use_cases

import com.example.postoffice.feature.domain.model.Account
import com.example.postoffice.feature.domain.repository.AccountRepository

class DeleteAccount(
    private val repository: AccountRepository
) {
    suspend operator fun invoke(account : Account){
        repository.deleteAccount(account)
    }
}