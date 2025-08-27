package org.ecews.e2si.features.authentication.domain.use_cases

import org.ecews.e2si.features.authentication.domain.repositories.AccountRepository

class GetAccountById(
    private val repository: AccountRepository
) {

    suspend operator fun invoke(id: Int){
        repository.getAccountById(id)
    }
}