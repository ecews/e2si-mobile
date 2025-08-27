package org.ecews.e2si.features.authentication.data.source

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow
import org.ecews.e2si.features.authentication.domain.models.Account


@Dao
interface AccountDao {

    @Query("SELECT * FROM account")
    fun getAccounts(): Flow<List<Account>>

    @Query("SELECT * FROM account WHERE id = :arg0")
    fun getAccountById(arg0: Int): Account?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertAccount(account: Account)

    @Delete
    fun deleteAccount(account: Account)
}