package com.metadent.metadentpatientimageuploader.data.repository

import coil.network.HttpException
import com.metadent.metadentpatientimageuploader.data.api.ApiService
import com.metadent.metadentpatientimageuploader.data.local.AppPreferences
import com.metadent.metadentpatientimageuploader.data.remote.request.LoginRequest
import com.metadent.metadentpatientimageuploader.data.remote.response.LoginResponse
import com.metadent.metadentpatientimageuploader.domain.repository.LoginRepository
import com.metadent.metadentpatientimageuploader.utils.Resource
import okio.IOException

class LoginRepositoryImpl(private val apiService: ApiService, private val preferences: AppPreferences):LoginRepository {
    override suspend fun login(loginRequest: LoginRequest): Resource<LoginResponse> =
       try {
           val response = apiService.login(loginRequest)

           if (response.status =="FAILED"){
               Resource.Error(response.status,response.payload)
           }

           if (response.status=="SUCCESS"){
               preferences.saveAuthToken(response.payload.token)
               preferences.saveUserData(response.payload.user)
               Resource.Success(response)
           }

           Resource.Success(response)
       }catch (e: IOException){
           Resource.Error("${e.message}")
       }catch (e:HttpException){
           Resource.Error("${e.message}")
       }
    }
