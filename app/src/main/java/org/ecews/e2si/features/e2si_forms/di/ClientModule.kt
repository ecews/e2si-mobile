package org.ecews.e2si.features.e2si_forms.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import org.ecews.e2si.core.database.E2SIDatabase
import org.ecews.e2si.features.e2si_forms.data.repositories.ClientRepositoryImpl
import org.ecews.e2si.features.e2si_forms.domain.repositories.ClientRepository
import org.ecews.e2si.features.e2si_forms.domain.use_cases.client.AddEditClient
import org.ecews.e2si.features.e2si_forms.domain.use_cases.client.ClientUseCases
import org.ecews.e2si.features.e2si_forms.domain.use_cases.client.DeleteClient
import org.ecews.e2si.features.e2si_forms.domain.use_cases.client.GetClientById
import org.ecews.e2si.features.e2si_forms.domain.use_cases.client.GetClients
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ClientModule {

    @Provides
    @Singleton
    fun provideClientRepository(database: E2SIDatabase) : ClientRepository {
        return ClientRepositoryImpl(database.clientDao)
    }

    @Provides
    @Singleton
    fun provideStockCases(repository: ClientRepository) : ClientUseCases {
        return ClientUseCases(
            insertClient = AddEditClient(repository),
            getClients = GetClients(repository),
            getClientById = GetClientById(repository),
            deleteClient = DeleteClient(repository)
        )
    }
}