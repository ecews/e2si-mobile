package org.ecews.e2si.features.authentication.domain.repositories
import kotlinx.coroutines.flow.Flow
import org.ecews.e2si.features.authentication.domain.models.Account


interface AccountRepository {
    fun getAccounts(): Flow<List<Account>>
    suspend fun getAccountById(id: Int): Account?

    suspend fun insertAccount(account: Account)

    suspend fun deleteAccount(account: Account)
}