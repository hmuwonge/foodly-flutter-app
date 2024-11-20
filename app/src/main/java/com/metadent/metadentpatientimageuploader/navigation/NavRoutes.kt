package com.metadent.metadentpatientimageuploader.navigation

sealed class NavRoutes(val route:String){
    data object Login:NavRoutes("login")
    data object PatientsList:NavRoutes("patients")
    data object PatientsDetails:NavRoutes("patients/{patientId}")
}
