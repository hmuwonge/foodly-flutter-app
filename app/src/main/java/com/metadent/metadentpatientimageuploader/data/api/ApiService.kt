package com.metadent.metadentpatientimageuploader.data.api

import com.google.gson.annotations.SerializedName
import com.metadent.metadentpatientimageuploader.data.remote.request.LoginRequest
import com.metadent.metadentpatientimageuploader.data.remote.request.RefreshTokenRequest
import com.metadent.metadentpatientimageuploader.data.remote.response.LoginResponse
import com.metadent.metadentpatientimageuploader.data.remote.response.PatientsDataResponse
import com.metadent.metadentpatientimageuploader.data.remote.response.Payload
import com.metadent.metadentpatientimageuploader.utils.ApiConstants.API_LOGIN
import com.metadent.metadentpatientimageuploader.utils.ApiConstants.PATIENT
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.POST

interface ApiService {
    @Headers("Accept:application/json")
    @POST(API_LOGIN)
    suspend fun login(@Body loginRequest: LoginRequest):LoginResponse

    @Headers("Accept:application/json")
    @POST("v1/auth/refresh")
     fun refreshToken(@Body refreshTokenRequest: RefreshTokenRequest):LoginResponse

    @Headers("Accept:application/json")
    @POST(PATIENT)
    suspend fun patients():PatientsDataResponse

}

data class ApiResponse(
    @SerializedName("status")
    val status:String,

    @SerializedName("payload")
    val payload: Payload
)