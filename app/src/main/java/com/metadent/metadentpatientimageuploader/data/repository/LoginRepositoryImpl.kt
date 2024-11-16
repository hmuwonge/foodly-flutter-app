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
    override suspend fun login(loginRequest: LoginRequest): Resource<LoginResponse> {
      return try {
           val response = apiService.login(loginRequest)

           when (response){
//               "SUCCESS"->{
//                   val payload = response.payload
//                   preferences.saveAuthToken(payload)
//                   preferences.saveUserData(payload.user)
//                   Resource.Success(LoginResponse.Success(payload.token,payload.user))
//               }
//
//               "FAIL"->{
//                   Resource.Error("Failed to login", LoginResponse.Failure("Unauthorized"))
//               }else->{
//                   Resource.Error("Unknow Error")
//               }
               is LoginResponse.Success->{
                   val token = response.token
                   val user = response.user

                   preferences.saveAuthToken(token)
                   preferences.saveUserData(user)

                   Resource.Success(response)
               }

               is LoginResponse.Failure->{
                   Resource.Error(response.message)
               }
           }

       }catch (e: IOException){
           Resource.Error("${e.message}")
       }catch (e:HttpException){
           Resource.Error("${e.message}")
       }
    }
    }
