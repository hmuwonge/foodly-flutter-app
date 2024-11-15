package com.metadent.metadentpatientimageuploader.data.remote.response


import com.google.gson.annotations.SerializedName
//
//data class LoginResponse(
//    @SerializedName("payload")
//    val payload: Payload,
//    @SerializedName("status")
//    val status: String
//)

sealed class LoginResponse{
    data class Success(val token:String, val user: User):LoginResponse()
    data class Failure(val message: String): LoginResponse()
}