package com.metadent.metadentpatientimageuploader.data.local

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.google.gson.Gson
import com.metadent.metadentpatientimageuploader.data.remote.response.User
import com.metadent.metadentpatientimageuploader.utils.Constants.AUTH_KEY
import com.metadent.metadentpatientimageuploader.utils.Constants.USER_KEY
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map

class AppPreferences(private val dataStore: DataStore<Preferences>) {
    private object PreferencesKey{
        val USERTOKEN = stringPreferencesKey(name="token")
        val USERDATA = stringPreferencesKey(name="user_details")
    }

    suspend fun saveAuthToken(token:String){
        dataStore.edit { preference->
            preference[AUTH_KEY]= setOf(token)
        }
    }

    suspend fun getUserToken():String?=dataStore.data.first()[AUTH_KEY]?.firstOrNull()


    suspend fun saveUserData(user: User){
        val gson=Gson()
        val userJson = gson.toJson(user)
        dataStore.edit {
            pref->pref[USER_KEY]=userJson
        }
    }

    suspend fun getUserData():User?{
        val gson =Gson()
        val userJson = dataStore.data.map {
            pref->pref[USER_KEY]
        }.firstOrNull()

        return userJson?.let { gson.fromJson(it,User::class.java) }
    }

}