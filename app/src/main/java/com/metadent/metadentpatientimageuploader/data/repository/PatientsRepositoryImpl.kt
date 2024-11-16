package com.metadent.metadentpatientimageuploader.data.repository

import com.metadent.metadentpatientimageuploader.data.api.ApiService
import com.metadent.metadentpatientimageuploader.data.remote.response.PatientsDataResponse
import com.metadent.metadentpatientimageuploader.domain.repository.PatientRepository
import com.metadent.metadentpatientimageuploader.utils.Resource
import retrofit2.HttpException
import java.io.IOException

class PatientsRepositoryImpl(private val apiService: ApiService):PatientRepository {
    override suspend fun fetchPatientsData(): Resource<PatientsDataResponse> =
        try {
            val res =apiService.patients()
            Resource.Success(res)
        }catch (e: IOException) {
            Resource.Error("${e.message}")
        } catch (e: HttpException) {
            Resource.Error("${e.message}")
        }

}