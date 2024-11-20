package com.metadent.metadentpatientimageuploader.di

import com.metadent.metadentpatientimageuploader.common.UiEvents
import com.metadent.metadentpatientimageuploader.data.local.AppPreferences
import com.metadent.metadentpatientimageuploader.data.remote.request.LoginRequest
import com.metadent.metadentpatientimageuploader.data.remote.request.RefreshTokenRequest
import com.metadent.metadentpatientimageuploader.data.remote.response.LoginResponse
import com.metadent.metadentpatientimageuploader.data.repository.LoginRepositoryImpl
import com.metadent.metadentpatientimageuploader.utils.Resource
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response
import timber.log.Timber
import javax.inject.Inject

class AuthInterceptor @Inject constructor(
    private val appPreferences: AppPreferences):Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val authToken =  runBlocking { appPreferences.getUserToken() }

        val request = chain.request().newBuilder().addHeader("Authorization","Bearer $authToken")
            .build()

        val response = chain.proceed(request)

//        if (response.code ==401){
//            //token expired, refresh it
//            val newToken = tokenProvider.refreshToken()
//
//            // retry the request with the new token
//            request = request.newBuilder()
//                .removeHeader("Authorization")
//                .addHeader("Authorization","Bearer $newToken")
//                .build()
//            return chain.proceed(request)
//        }

        return response
    }

}

class TokenProvider @Inject constructor(private val appPreferences: AppPreferences, private val loginRepositoryImpl: LoginRepositoryImpl){
    private val authToken = runBlocking { appPreferences.getUserToken() }
    private var token: String= authToken.toString()

    fun getToken(): String{
        return token
    }


//    suspend fun refreshToken():String{
//        val loginResult= RefreshTokenRequest(token=token.trim())
//       val refreshResults= loginRepositoryImpl.refreshToken(
//            refreshTokenRequest = loginResult
//        )
//
//        when (val result = refreshResults.data.) {
//            is Resource.Success -> {
//                val payload = result.data
//
//                // Ensure the payload is of type LoginResponse.Success
//                if (payload is LoginResponse.Success){
//                    val token = payload.token
//                    val user = payload.user
//
//                    // Save token and user data
//                    appPreferences.saveAuthToken(token)
//                    appPreferences.saveUserData(user)
//
//                }else
//                    Timber.e("Unexpected payload type: $payload")
//            }
//
//            is Resource.Error -> {
//                val errorMessage = result.status
//            }
//
//            else -> {
//                if (result != null) {
//                    UiEvents.SnackBarEvents(
//                        (result.status ?: "Error!").toString(),
//                    )
//                }
//            }
//        }
//
//    }
}