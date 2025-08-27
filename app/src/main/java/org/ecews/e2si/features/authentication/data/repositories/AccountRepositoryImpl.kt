package org.ecews.e2si.features.authentication.data.repositories

import kotlinx.coroutines.flow.Flow
import org.ecews.e2si.features.authentication.data.source.AccountDao
import org.ecews.e2si.features.authentication.domain.models.Account
import org.ecews.e2si.features.authentication.domain.repositories.AccountRepository

class AccountRepositoryImpl(
    private val accountDao: AccountDao
) : AccountRepository {
    override fun getAccounts(): Flow<List<Account>> {
        return accountDao.getAccounts()
    }

    override suspend fun getAccountById(id: Int): Account? {
        return accountDao.getAccountById(id)
    }

    override suspend fun insertAccount(account: Account) {
        accountDao.insertAccount(account)
    }

    override suspend fun deleteAccount(account: Account) {
        accountDao.deleteAccount(account)
    }
}