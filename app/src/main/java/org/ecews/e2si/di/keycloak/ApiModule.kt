package org.ecews.e2si.di.keycloak

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import org.ecews.e2si.features.authentication.data.source.AccountRepository
import org.ecews.e2si.features.authentication.data.source.KeycloakApiService
import org.ecews.e2si.features.e2si_forms.domain.repositories.AppointmentRepository
import org.ecews.e2si.features.e2si_forms.data.source.PatientService
import org.ecews.e2si.features.e2si_forms.domain.repositories.ConsultationRepository
import org.ecews.e2si.features.e2si_forms.domain.repositories.FollowUpRepository
import org.ecews.e2si.features.e2si_forms.domain.repositories.StatisticalRepository
import retrofit2.Retrofit
import javax.inject.Named

@Module
@InstallIn(SingletonComponent::class)
object ApiModule {
    @Provides
    fun provideKeycloakApiService(@Named("ApplicationServer1") retrofit: Retrofit): KeycloakApiService {
        return retrofit.create(KeycloakApiService::class.java)
    }

    @Provides
    fun provideAccountRepository(@Named("ApplicationServer") retrofit: Retrofit): AccountRepository {
        return retrofit.create(AccountRepository::class.java)
    }

    @Provides
    fun providePatientService(@Named("ApplicationServer") retrofit: Retrofit): PatientService {
        return retrofit.create(PatientService::class.java)
    }

    @Provides
    fun provideAppointmentService(@Named("ApplicationServer") retrofit: Retrofit): AppointmentRepository {
        return retrofit.create(AppointmentRepository::class.java)
    }

    @Provides
    fun provideConsultationRepository(@Named("ApplicationServer") retrofit: Retrofit): ConsultationRepository {
        return retrofit.create(ConsultationRepository::class.java)
    }

    @Provides
    fun provideFollowUpRepository(@Named("ApplicationServer") retrofit: Retrofit): FollowUpRepository {
        return retrofit.create(FollowUpRepository::class.java)
    }

    @Provides
    fun provideStatisticalRepository(@Named("ApplicationServer") retrofit: Retrofit): StatisticalRepository {
        return retrofit.create(StatisticalRepository::class.java)
    }

}