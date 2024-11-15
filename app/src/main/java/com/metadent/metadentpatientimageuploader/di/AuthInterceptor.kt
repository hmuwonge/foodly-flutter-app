package com.metadent.metadentpatientimageuploader.di

import com.metadent.metadentpatientimageuploader.data.local.AppPreferences
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject

class AuthInterceptor @Inject constructor(private val appPreferences: AppPreferences):Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val authToken = runBlocking { appPreferences.getUserToken() }

        val request = chain.request().newBuilder().addHeader("Authorization","Bearer $authToken")
            .build()

        return chain.proceed(request)
    }


}