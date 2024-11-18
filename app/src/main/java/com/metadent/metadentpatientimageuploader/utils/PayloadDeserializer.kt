package com.metadent.metadentpatientimageuploader.utils

import android.annotation.SuppressLint
import com.google.gson.GsonBuilder
import com.google.gson.JsonDeserializationContext
import com.google.gson.JsonDeserializer
import com.google.gson.JsonElement
import com.google.gson.JsonParseException
import com.metadent.metadentpatientimageuploader.data.remote.response.LoginResponse
import com.metadent.metadentpatientimageuploader.data.remote.response.LoginResponseAdapter
import com.metadent.metadentpatientimageuploader.data.remote.response.Payload
import com.metadent.metadentpatientimageuploader.data.remote.response.User
import java.lang.reflect.Type

class PayloadDeserializer:JsonDeserializer<Payload> {
    @SuppressLint("SuspiciousIndentation")
    override fun deserialize(
        json: JsonElement?,
        typeOfT: Type?,
        context: JsonDeserializationContext?,
    ): Payload {
        if (json == null) throw JsonParseException("JsonElement is null")
//        if (json != null) {
            return if (json.isJsonObject){

                val jsonObject = json.asJsonObject
                val token = jsonObject.get("token")?.asString ?:""
                val user = jsonObject.get("user")?.let {
                    context!!.deserialize<User>(it,User::class.java)
                }?: throw JsonParseException("User field is missing")
                Payload.SuccessPayload(token,user)
            }else{
                Payload.FailurePayload(json.asString)
            }
//        }
    }

}

// Registering the deserializer
val gson = GsonBuilder()
    .registerTypeAdapter(Payload::class.java, PayloadDeserializer())
    .registerTypeAdapter(LoginResponse::class.java, LoginResponseAdapter())
    .create()