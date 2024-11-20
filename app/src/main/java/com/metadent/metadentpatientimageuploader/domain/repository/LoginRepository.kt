package com.metadent.metadentpatientimageuploader.domain.repository

import com.metadent.metadentpatientimageuploader.data.remote.request.LoginRequest
import com.metadent.metadentpatientimageuploader.data.remote.request.RefreshTokenRequest
import com.metadent.metadentpatientimageuploader.data.remote.response.LoginResponse
import com.metadent.metadentpatientimageuploader.utils.Resource

interface LoginRepository {
    suspend fun login(loginRequest: LoginRequest): Resource<LoginResponse>
    suspend fun refreshToken(refreshTokenRequest: RefreshTokenRequest): Resource<LoginResponse>
}