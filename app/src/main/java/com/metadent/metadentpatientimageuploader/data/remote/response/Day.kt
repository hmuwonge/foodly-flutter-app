package com.metadent.metadentpatientimageuploader.data.remote.response


import com.google.gson.annotations.SerializedName

data class Day(
    @SerializedName("break_time")
    val breakTime: List<Any>,
    @SerializedName("day")
    val day: Int,
    @SerializedName("end-time")
    val endTime: String,
    @SerializedName("start-time")
    val startTime: String
)