package com.metadent.metadentpatientimageuploader.data.remote.response


import com.google.gson.annotations.SerializedName

data class SinglePatientResponse(
    @SerializedName("payload")
    val payload: PatientPayload,
    @SerializedName("status")
    val status: String
)