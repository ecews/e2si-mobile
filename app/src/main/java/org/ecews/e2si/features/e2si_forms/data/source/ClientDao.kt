package org.ecews.e2si.features.e2si_forms.data.source

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow
import org.ecews.e2si.features.e2si_forms.domain.models.Client

@Dao
interface ClientDao {
    @Query("SELECT * FROM client")
    fun getClients(): Flow<List<Client>>

    @Query("SELECT * FROM client WHERE id = :arg0")
    fun getClientById(arg0: Int): Client?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertClient(client: Client)

    @Delete
    fun deleteClient(client: Client)
}