package com.metadent.metadentpatientimageuploader.data.repository

import coil.network.HttpException
import com.metadent.metadentpatientimageuploader.data.api.ApiService
import com.metadent.metadentpatientimageuploader.data.local.AppPreferences
import com.metadent.metadentpatientimageuploader.data.remote.request.LoginRequest
import com.metadent.metadentpatientimageuploader.data.remote.response.LoginResponse
import com.metadent.metadentpatientimageuploader.domain.repository.LoginRepository
import com.metadent.metadentpatientimageuploader.utils.Resource
import okio.IOException
import timber.log.Timber

class LoginRepositoryImpl(private val apiService: ApiService, private val preferences: AppPreferences):LoginRepository {
    override suspend fun login(loginRequest: LoginRequest): Resource<LoginResponse> =
       try {
           val response = apiService.login(loginRequest)

           when (response){
               is LoginResponse.Success->{
                   Resource.Success(response.copy())
               }

               is LoginResponse.Failure->{
                   Resource.Error( response.message)
               }
           }

       }catch (e: IOException){
           Resource.Error("Error::: ${e.message}")
       }catch (e:HttpException){
           Resource.Error("Error::: ${e.message}")
       }
    }

