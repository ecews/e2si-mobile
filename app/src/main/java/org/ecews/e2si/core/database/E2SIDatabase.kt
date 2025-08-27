package org.ecews.e2si.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import org.ecews.e2si.features.authentication.data.source.AccountDao
import org.ecews.e2si.features.authentication.domain.models.Account
import org.ecews.e2si.features.e2si_forms.data.source.ClientDao
import org.ecews.e2si.features.e2si_forms.domain.models.Client

@Database(
    entities = [Account::class, Client::class],
    version = 1,
    exportSchema = true
)
@TypeConverters(value = [
    RoomConverters::class, /*StockConverters::class,
    CovidVaccinationConverters::class*/
])
abstract class E2SIDatabase: RoomDatabase() {
    abstract val accountDao: AccountDao
    abstract val clientDao: ClientDao
    companion object {
        const val DATABASE_NAME = "e2si_db"

        val migration1To3 = object : Migration(1, 2){
            override fun migrate(database: SupportSQLiteDatabase) {
                val statement = """
                    
                """.trimIndent()
                database.execSQL(statement)
            }

        }
    }

}