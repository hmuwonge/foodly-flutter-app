package com.metadent.metadentpatientimageuploader.domain.repository

import com.metadent.metadentpatientimageuploader.data.remote.response.PatientsDataResponse
import com.metadent.metadentpatientimageuploader.utils.Resource

interface PatientRepository {
    suspend fun fetchPatientsData(): Resource<PatientsDataResponse>

}