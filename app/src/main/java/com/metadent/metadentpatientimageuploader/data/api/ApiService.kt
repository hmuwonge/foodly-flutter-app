package com.metadent.metadentpatientimageuploader.data.api

import com.metadent.metadentpatientimageuploader.data.remote.request.LoginRequest
import com.metadent.metadentpatientimageuploader.data.remote.response.LoginResponse
import com.metadent.metadentpatientimageuploader.utils.ApiConstants.API_LOGIN
import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST

interface ApiService {
    @Headers("Accept:application/json")
    @POST(API_LOGIN)
    suspend fun login(@Body loginRequest: LoginRequest):LoginResponse

}