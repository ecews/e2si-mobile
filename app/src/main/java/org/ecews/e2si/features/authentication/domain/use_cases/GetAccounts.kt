package org.ecews.e2si.features.authentication.domain.use_cases

import org.ecews.e2si.features.authentication.domain.repositories.AccountRepository


class GetAccounts(
    private val repository: AccountRepository
) {

}