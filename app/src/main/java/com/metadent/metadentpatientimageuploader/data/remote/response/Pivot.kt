package com.metadent.metadentpatientimageuploader.data.remote.response


import com.google.gson.annotations.SerializedName

data class Pivot(
    @SerializedName("permission_id")
    val permissionId: Int,
    @SerializedName("role_id")
    val roleId: Int
)