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
    suspend operator fun invoke(): PatientsResults{
        return PatientsResults(result = repository.fetchPatientsData())
    }
}