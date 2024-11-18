package com.metadent.metadentpatientimageuploader.di

import android.app.Application
import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStoreFile
import com.metadent.metadentpatientimageuploader.data.api.ApiService
import com.metadent.metadentpatientimageuploader.data.local.AppPreferences
import com.metadent.metadentpatientimageuploader.data.local.LocalUserManagerImpl
import com.metadent.metadentpatientimageuploader.data.repository.LoginRepositoryImpl
import com.metadent.metadentpatientimageuploader.data.repository.PatientsRepositoryImpl
import com.metadent.metadentpatientimageuploader.domain.manager.LocalUserManager
import com.metadent.metadentpatientimageuploader.domain.repository.LoginRepository
import com.metadent.metadentpatientimageuploader.domain.repository.PatientRepository
import com.metadent.metadentpatientimageuploader.domain.useCase.AppEntryUseCase
import com.metadent.metadentpatientimageuploader.domain.useCase.PatientsUseCase
import com.metadent.metadentpatientimageuploader.domain.useCase.ReadAppEntryUseCase
import com.metadent.metadentpatientimageuploader.domain.useCase.SaveAppEntryUseCase
import com.metadent.metadentpatientimageuploader.utils.Constants.AUTH_PREFERENCES
import com.metadent.metadentpatientimageuploader.utils.Constants.BASE_URL
import com.metadent.metadentpatientimageuploader.utils.gson
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun providePreferenceDataStore(@ApplicationContext context: Context):
            DataStore<Preferences> =
        PreferenceDataStoreFactory.create(produceFile = {
            context.preferencesDataStoreFile(AUTH_PREFERENCES)
        })

    @Provides
    @Singleton
    fun provideLoginRepository(apiService: ApiService,preferences: AppPreferences)
    :LoginRepository=LoginRepositoryImpl(apiService=apiService,preferences=preferences)


    @Provides
    @Singleton
    fun provideAppPreferences(dataStore: DataStore<Preferences>)=AppPreferences(dataStore)

    @Provides
    @Singleton
    fun provideApiService(authInterceptor: AuthInterceptor):ApiService{
        val loggingInterceptor= HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY)

        val client= OkHttpClient.Builder().addInterceptor(loggingInterceptor)
            .addInterceptor(authInterceptor)
            .build()

        return Retrofit
            .Builder()
            .baseUrl(BASE_URL)
//            .addConverterFactory(GsonConverterFactory.create())
            .addConverterFactory(GsonConverterFactory.create(gson))
            .client(client)
            .build()
            .create(ApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideLocalUserManager(application: Application):LocalUserManager=LocalUserManagerImpl(application)

    @Provides
    @Singleton
    fun providesAppEntryUseCases(localUserManager: LocalUserManager)=AppEntryUseCase(
        readAppEntryUseCase = ReadAppEntryUseCase(localUserManager),
       saveAppEntryUseCase=SaveAppEntryUseCase(localUserManager)
    )

    @Provides
    @Singleton
    fun providesPatientUseCase(repository: PatientRepository):PatientsUseCase= PatientsUseCase(repository)

    @Provides
    @Singleton
    fun providePatientsRepository(apiService: ApiService,preferences: AppPreferences): PatientRepository=PatientsRepositoryImpl(apiService=apiService)
}