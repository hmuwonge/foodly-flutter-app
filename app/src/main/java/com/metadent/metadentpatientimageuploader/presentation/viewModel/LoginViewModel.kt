package com.metadent.metadentpatientimageuploader.presentation.viewModel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.metadent.metadentpatientimageuploader.common.AuthState
import com.metadent.metadentpatientimageuploader.common.TextFieldState
import com.metadent.metadentpatientimageuploader.common.UiEvents
import com.metadent.metadentpatientimageuploader.data.local.AppPreferences
import com.metadent.metadentpatientimageuploader.data.remote.response.LoginResponse
import com.metadent.metadentpatientimageuploader.domain.useCase.LoginUseCase
import com.metadent.metadentpatientimageuploader.navigation.NavRoutes
import com.metadent.metadentpatientimageuploader.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject


@HiltViewModel
class LoginViewModel @Inject constructor(private val loginUseCase: LoginUseCase,
    private val appPreferences: AppPreferences):ViewModel() {
    private val _eventFlow = MutableSharedFlow<UiEvents>()
    val eventFlow = _eventFlow.asSharedFlow()

    private var _loginState = mutableStateOf(AuthState())
    val loginState: State<AuthState> = _loginState

    private val _emailState = mutableStateOf(TextFieldState())
    val emailState: State<TextFieldState> = _emailState

    fun setEmail(value: String) {
        _emailState.value = emailState.value.copy(text = value)
    }

    private val _passwordState = mutableStateOf(TextFieldState())
    val passwordState: State<TextFieldState> = _passwordState

    fun setPassword(value: String) {
        _passwordState.value = passwordState.value.copy(text = value)
    }

    fun signUpUser() {
        Timber.tag("signup check")
        viewModelScope.launch {
            _loginState.value = loginState.value.copy(isLoading = true)

            val loginResult =
                loginUseCase(
                    email = emailState.value.text,
                    password = passwordState.value.text,
                )

            Timber.tag("login response").d(loginResult.result.toString())

            _loginState.value = loginState.value.copy(isLoading = false)

            if (loginResult.emailError != null ||  loginResult.passwordError != null) {
                if (loginResult.emailError != null) {
                    _emailState.value = emailState.value.copy(error = loginResult.emailError)
                    Timber.d("Email error: ${loginResult.emailError}")
                }

                if (loginResult.passwordError != null) {
                    _passwordState.value = passwordState.value.copy(error = loginResult.passwordError)
                    Timber.d("Password error: ${loginResult.passwordError}")
                }
            }

            when (val result = loginResult.result) {
                is Resource.Success -> {
                    val payload = result.data

                    // Ensure the payload is of type LoginResponse.Success
                    if (payload is LoginResponse.Success){
                        val token = payload.token
                        val user = payload.user

                        // Save token and user data
                        appPreferences.saveAuthToken(token)
                        appPreferences.saveUserData(user)

                        Timber.tag("ViewModel Message:").d("Token: $token, User: $user")
                        _eventFlow.emit(
                            UiEvents.SnackBarEvents(
                                "Logged In successfully",
                            ),
                        )

                        delay(300)
                        _eventFlow.emit(
                            UiEvents.NavigationEvent("patients"),
//                         NavRoutes.PatientsList.route
                        )
                    }else
                        Timber.e("Unexpected payload type: $payload")
                }

                is Resource.Error -> {
                    val errorMessage = result.status
                    _eventFlow.emit(
                        UiEvents.SnackBarEvents(
                            errorMessage ?: "An error occurred"
                        ),
                    )
                }

                else -> {
                    if (result != null) {
                        UiEvents.SnackBarEvents(
                            (result.status ?: "Error!").toString(),
                        )
                    }
                }
            }
        }
    }
}