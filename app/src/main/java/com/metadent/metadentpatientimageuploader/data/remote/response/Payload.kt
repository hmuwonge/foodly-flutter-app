package com.metadent.metadentpatientimageuploader.data.remote.response


import com.google.gson.annotations.SerializedName
//
//data class Payload(
////    @SerializedName("expires_in")
////    val expiresIn: Int,
////    @SerializedName("permissions")
////    val permissions: List<String>,
////    @SerializedName("roles")
////    val roles: List<String>,
//    @SerializedName("token")
//    val token: String,
//    @SerializedName("user")
//    val user: User
//
sealed class Payload {
    data class SuccessPayload(
        @SerializedName("token") val token: String,
        @SerializedName("user") val user: User
    ) : Payload()

    data class FailurePayload(
        val message: String
    ) : Payload()
}
