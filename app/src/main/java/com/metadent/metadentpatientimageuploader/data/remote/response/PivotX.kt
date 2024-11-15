package com.metadent.metadentpatientimageuploader.data.remote.response


import com.google.gson.annotations.SerializedName

data class PivotX(
    @SerializedName("model_id")
    val modelId: Int,
    @SerializedName("model_type")
    val modelType: String,
    @SerializedName("role_id")
    val roleId: Int
)