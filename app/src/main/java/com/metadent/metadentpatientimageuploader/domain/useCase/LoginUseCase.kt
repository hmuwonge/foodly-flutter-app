package com.metadent.metadentpatientimageuploader.domain.useCase

import com.metadent.metadentpatientimageuploader.data.models.LoginResult
import com.metadent.metadentpatientimageuploader.data.remote.request.LoginRequest
import com.metadent.metadentpatientimageuploader.domain.repository.LoginRepository
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val repository: LoginRepository
) {
    suspend operator fun invoke(
        email:String,
        password:String
    ):LoginResult{
        val emailError = if (email.isBlank()) "Email cannot be blank" else null
        val passwordError = if (password.isBlank()) "Password cannot be blank" else null

        if (passwordError != null){
            return LoginResult(passwordError=passwordError)
        }
        if (emailError != null){
            return LoginResult(emailError=emailError)
        }

        val loginResult= LoginRequest(email=email.trim(),password=password.trim())

        val res =LoginResult(result = repository.login(loginResult))
        return res
    }
}