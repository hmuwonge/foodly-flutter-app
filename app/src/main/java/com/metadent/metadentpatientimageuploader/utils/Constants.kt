package com.metadent.metadentpatientimageuploader.utils

import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey

object Constants {
    const val BASE_URL = "http://192.168.0.133:8000/api/"
    const val AUTH_PREFERENCES = "AUTH_PREF"
    const val APP_ENTRY = "appEntry"
    val AUTH_KEY = stringSetPreferencesKey("auth_key")
    val USER_KEY = stringPreferencesKey("user_key")
    const val USER_SETTINGS = "userSettings"
}


object ApiConstants{
    const val API_LOGIN="v1/auth/login"
    const val PATIENT="v3/appointments/patients/searchApproved?keyword="
}