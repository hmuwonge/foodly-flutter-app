package com.metadent.metadentpatientimageuploader.presentation.viewModel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.metadent.metadentpatientimageuploader.common.AuthState
import com.metadent.metadentpatientimageuploader.common.TextFieldState
import com.metadent.metadentpatientimageuploader.common.UiEvents
import com.metadent.metadentpatientimageuploader.data.local.AppPreferences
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

            when (loginResult.result) {
                is Resource.Success -> {
                    Timber.tag("view model message:").d(
                        loginResult.result
                            .message
                            .toString(),
                    )
                    val result = loginResult.result
                    result.data?.payload?.let { appPreferences.saveAuthToken(it.token) }
                    Timber.tag("token value").d(appPreferences.getUserToken())
                    result.data?.payload?.let { appPreferences.saveUserData(it.user) }

                    Timber.tag("user value").d(appPreferences.getUserData().toString())

                    _eventFlow.emit(
                        UiEvents.SnackBarEvents(
                            (loginResult.result.data?.payload ?: "Success!").toString(),
                        ),
                    )
                    delay(500)
                    _eventFlow.emit(
                        UiEvents.NavigationEvent("patients"),
//                         NavRoutes.PatientsList.route
                    )
                }
                is Resource.Error -> {
                    Timber.tag("error model message:").d(
                        loginResult.result.message.toString(),
                    )
                    _eventFlow.emit(
                        UiEvents.SnackBarEvents(
                            loginResult.result.message ?: "Error!",
                        ),
                    )
                }
                else -> {
                    UiEvents.SnackBarEvents(
                        (loginResult.result?.data?.payload ?: "Error!").toString(),
                    )
                }
            }
        }
    }
}