package com.metadent.metadentpatientimageuploader.presentation.viewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.metadent.metadentpatientimageuploader.data.local.AppPreferences
import com.metadent.metadentpatientimageuploader.domain.useCase.AppEntryUseCase
import com.metadent.metadentpatientimageuploader.navigation.NavRoutes
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val appEntryUseCase: AppEntryUseCase,
    private val appPreferences: AppPreferences):ViewModel() {
    var startScreen by mutableStateOf(NavRoutes.Login.route)

    init {
        viewModelScope.launch {
            val getToken = appPreferences.getUserToken()
            this@MainViewModel.startScreen =  if (getToken != null) {
                Timber.d("user token found: $getToken")
                NavRoutes.PatientsList.route
            } else {
                NavRoutes.Login.route
            }
        }
        /*
        appEntryUseCase.readAppEntryUseCase().onEach { shouldStartFromScreen->
        startScreen =
        if (shouldStartFromScreen){
        val getToken = appPreferences.getUserToken()

        if (getToken != null) {
        NavRoutes.PatientsList.route
        }
        }else {
        NavRoutes.Login.route
        }
        }.launchIn(viewModelScope)
        */
    }
}