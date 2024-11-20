package com.metadent.metadentpatientimageuploader.presentation.viewModel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.metadent.metadentpatientimageuploader.data.remote.response.Patient
import com.metadent.metadentpatientimageuploader.domain.useCase.PatientsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

@HiltViewModel
class PatientDetailsViewModel @Inject constructor(
    private  val savedStateHandle: SavedStateHandle,
    private  val patientsUseCase: PatientsUseCase
):ViewModel() {
    var patientState = mutableStateOf<Patient?>(null)

    init {
        viewModelScope.launch {
            val patientId = savedStateHandle.get<Int>("patientId") ?: ""
            Timber.tag("patient id").d(patientId.toString())
            patientState.value = patientsUseCase.getProperty(patientId)
        }
    }
}