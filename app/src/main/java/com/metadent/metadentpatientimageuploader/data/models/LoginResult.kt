package com.metadent.metadentpatientimageuploader.data.models

import com.metadent.metadentpatientimageuploader.data.remote.response.LoginResponse
import com.metadent.metadentpatientimageuploader.utils.Resource

data class LoginResult(
    val emailError:String?=null,
    val passwordError:String?=null,
    val result:Resource<LoginResponse>?=null
)
