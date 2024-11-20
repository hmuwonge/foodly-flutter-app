package com.metadent.metadentpatientimageuploader.data.remote.response


import com.google.gson.annotations.SerializedName

data class BranchName(
    @SerializedName("name")
    val name: String
)