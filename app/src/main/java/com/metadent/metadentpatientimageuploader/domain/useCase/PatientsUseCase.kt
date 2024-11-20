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

    suspend operator fun invoke(): PatientsResults{
        val response = PatientsResults(result = repository.fetchPatientsData())

        when (val result = response.result){
            is Resource.Error -> {
                Timber.tag("response from patients").d(result.data?.message.toString())
                UiEvents.SnackBarEvents(result.data?.message ?:"Error!")
            }
            is Resource.Loading -> {

            }
            is Resource.Success ->{
                cachedPatients = result.data?.payload ?: emptyList()
            }

            null -> TODO()
        }

        return response
    }

    fun getProperty(id: Comparable<*>): Patient? =
        cachedPatients.firstOrNull {
            it.id == id
        }
}