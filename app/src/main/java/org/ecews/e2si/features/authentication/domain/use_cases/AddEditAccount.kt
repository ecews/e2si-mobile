package org.ecews.e2si.features.authentication.domain.use_cases

import org.ecews.e2si.features.authentication.domain.models.Account
import org.ecews.e2si.features.authentication.domain.repositories.AccountRepository

class AddEditAccount(
    private val repository: AccountRepository
) {

    suspend operator fun invoke(account: Account){
        repository.insertAccount(account)
    }
}