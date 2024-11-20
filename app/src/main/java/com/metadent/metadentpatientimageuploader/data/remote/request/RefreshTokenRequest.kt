package com.metadent.metadentpatientimageuploader.data.remote.request

import com.google.gson.annotations.SerializedName

data class RefreshTokenRequest( @SerializedName("token")
                                val token: String,)
