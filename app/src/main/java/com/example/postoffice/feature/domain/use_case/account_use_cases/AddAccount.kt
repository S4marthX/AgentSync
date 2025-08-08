package com.example.postoffice.feature.domain.use_case.account_use_cases

import com.example.postoffice.feature.domain.model.Account
import com.example.postoffice.feature.domain.model.InvalidAccountException
import com.example.postoffice.feature.domain.repository.AccountRepository

class AddAccount(
    private val repository: AccountRepository
) {

    @Throws(InvalidAccountException::class)
    suspend operator fun invoke(account: Account) : Long{
        if (account.name.isBlank()){
            throw InvalidAccountException("The name of the note cannot be empty!")
        }
        if (account.instAmount <= 0){
            throw InvalidAccountException("Amount cannot be 0 or less than 0!")
        }
        return repository.insertAccount(account)
    }
}