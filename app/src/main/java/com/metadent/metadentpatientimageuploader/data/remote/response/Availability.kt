package com.metadent.metadentpatientimageuploader.data.remote.response


import com.google.gson.annotations.SerializedName

data class Availability(
    @SerializedName("days")
    val days: List<Day>,
    @SerializedName("label")
    val label: String,
    @SerializedName("week")
    val week: Int
)