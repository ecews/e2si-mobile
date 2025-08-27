package org.ecews.e2si.di.module

import android.app.Application
import androidx.room.Room
import org.ecews.e2si.core.database.E2SIDatabase
import org.ecews.e2si.features.authentication.data.repositories.AccountRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import org.ecews.e2si.features.authentication.domain.repositories.AccountRepository
import org.ecews.e2si.features.authentication.domain.repositories.AuthenticationRepository
import org.ecews.e2si.features.authentication.domain.use_cases.AccountUseCases
import org.ecews.e2si.features.authentication.domain.use_cases.AddEditAccount
import org.ecews.e2si.features.authentication.domain.use_cases.DeleteAccount
import org.ecews.e2si.features.authentication.domain.use_cases.GetAccountById
import org.ecews.e2si.features.authentication.domain.use_cases.validators.ValidatePassword
import org.ecews.e2si.features.authentication.domain.use_cases.validators.ValidateUserName
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    fun provideRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl("http://localhost:4040/")
            .addConverterFactory(MoshiConverterFactory.create())
            .build()
    }

    @Provides
    fun provideAuthenticationRepository(retrofit: Retrofit): AuthenticationRepository {
        return retrofit.create(AuthenticationRepository::class.java)
    }

    @Provides
    @Singleton
    fun provideVAX360Database(application: Application): E2SIDatabase {
        return Room.databaseBuilder(
            application,
            E2SIDatabase::class.java,
            E2SIDatabase.DATABASE_NAME
        ).allowMainThreadQueries()
            .addMigrations(E2SIDatabase.migration1To3)
            .build()
    }

    @Provides
    @Singleton
    fun provideAccountRepository(database: E2SIDatabase) : AccountRepository {
        return AccountRepositoryImpl(database.accountDao)
    }

    @Provides
    @Singleton
    fun provideAccountUseCases(repository: AccountRepository) : AccountUseCases {
        return AccountUseCases(
            insertAccount = AddEditAccount(repository),
            deleteAccount = DeleteAccount(repository),
            getAccountById = GetAccountById(repository),
            validatePassword = ValidatePassword(),
            validateUserName = ValidateUserName()

        )
    }

}