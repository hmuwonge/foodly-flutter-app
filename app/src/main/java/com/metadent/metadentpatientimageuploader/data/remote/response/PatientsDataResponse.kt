package com.metadent.metadentpatientimageuploader.data.remote.response


import com.google.gson.annotations.SerializedName

data class PatientsDataResponse(
    @SerializedName("message")
    val message: String,
    @SerializedName("payload")
    val payload: List<Patient>,
    @SerializedName("status")
    val status: Boolean
)