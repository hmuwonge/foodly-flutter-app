package com.metadent.metadentpatientimageuploader.data.remote.response


import com.google.gson.JsonDeserializationContext
import com.google.gson.JsonDeserializer
import com.google.gson.JsonElement
import com.google.gson.JsonParseException
import com.google.gson.annotations.SerializedName
import timber.log.Timber
import java.lang.reflect.Type

//
//data class LoginResponse(
//    @SerializedName("payload")
//    val payload: Payload,
//    @SerializedName("status")
//    val status: String,
//)

sealed class LoginResponse{
    data class Success(
      @SerializedName("token")  val token:String,
      @SerializedName("user")  val user: User
    ):LoginResponse()

    data class Failure(
        val message: String
    ): LoginResponse()
}


class LoginResponseAdapter : JsonDeserializer<LoginResponse> {
    override fun deserialize(
        json: JsonElement,
        typeOfT: Type,
        context: JsonDeserializationContext
    ): LoginResponse {
        val jsonObject = json.asJsonObject
        val status = jsonObject.get("status").asString

        return when (status) {
            "SUCCESS" -> {
                val payload = jsonObject.getAsJsonObject("payload")
                val token = payload.get("token").asString
                val user = context.deserialize<User>(payload.get("user"), User::class.java)
                LoginResponse.Success(token, user)
            }
            "FAIL" -> {
                val message = jsonObject.get("payload").asString
                LoginResponse.Failure(message)
            }
            else -> throw JsonParseException("Unknown status: $status")
        }
    }
}

