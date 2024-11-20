package com.metadent.metadentpatientimageuploader.presentation.viewModel

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.metadent.metadentpatientimageuploader.common.UiEvents
import com.metadent.metadentpatientimageuploader.data.remote.response.Patient
import com.metadent.metadentpatientimageuploader.data.remote.response.PatientsDataResponse
import com.metadent.metadentpatientimageuploader.domain.useCase.PatientsUseCase
import com.metadent.metadentpatientimageuploader.presentation.LoadingState
import com.metadent.metadentpatientimageuploader.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import timber.log.Timber
import javax.inject.Inject

@HiltViewModel
class PatientsViewModel @Inject constructor(private val patientsUseCase: PatientsUseCase):ViewModel() {

    private var _loadingState = mutableStateOf(LoadingState())
    val loadingState:State<LoadingState>  = _loadingState
    val patientsListState: MutableState<List<Patient>> = mutableStateOf(emptyList())

    suspend fun getPatientsData():Any =
        try {
            _loadingState.value = loadingState.value.copy(isLoading = true)

            val fetchPatientResult = patientsUseCase()

            _loadingState.value = loadingState.value.copy(isLoading = false)

            when (val result = fetchPatientResult.result){
                is Resource.Error -> {
                    Timber.tag("response from patients").d(result.data?.message.toString())
                    UiEvents.SnackBarEvents(result.data?.message ?:"Error!")
                }
                is Resource.Loading -> {

                }
                is Resource.Success ->{
                    patientsListState.value = result.data?.payload ?: emptyList()
                }

                null -> TODO()
            }
        } catch (e: Exception) {
            Timber.tag("error").d(e)
        }

}