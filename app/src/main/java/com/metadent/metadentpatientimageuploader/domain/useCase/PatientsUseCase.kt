package com.metadent.metadentpatientimageuploader.domain.useCase

import com.metadent.metadentpatientimageuploader.common.UiEvents
import com.metadent.metadentpatientimageuploader.data.models.PatientsResults
import com.metadent.metadentpatientimageuploader.data.remote.response.Patient
import com.metadent.metadentpatientimageuploader.domain.repository.PatientRepository
import com.metadent.metadentpatientimageuploader.utils.Resource
import timber.log.Timber
import javax.inject.Inject

class PatientsUseCase
@Inject constructor(private val repository: PatientRepository){
    private var cachedPatients = listOf<Patient>()

    suspend fun patients(): PatientsResults{
        val fetchPatientsResults=PatientsResults(result = repository.fetchPatientsData())

        when (fetchPatientsResults.result){
            is Resource.Success ->
                cachedPatients = fetchPatientsResults.result.data?.payload ?: emptyList()

            is Resource.Error -> {
                Timber.tag("response has an error").d(fetchPatientsResults.result.data?.message)
                UiEvents.SnackBarEvents(fetchPatientsResults.result.data?.message ?: "Error")
            }

            is Resource.Loading->{}
            null -> TODO()
        }

        return fetchPatientsResults
    }
}