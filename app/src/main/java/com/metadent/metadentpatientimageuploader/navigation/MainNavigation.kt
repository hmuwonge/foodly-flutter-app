package com.metadent.metadentpatientimageuploader.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.metadent.metadentpatientimageuploader.RoutesNavigator
import com.metadent.metadentpatientimageuploader.presentation.home.PatientScreen
import com.metadent.metadentpatientimageuploader.presentation.auth.LoginScreen
import com.metadent.metadentpatientimageuploader.presentation.home.PatientDetails
import com.metadent.metadentpatientimageuploader.presentation.viewModel.PatientDetailsViewModel
import com.metadent.metadentpatientimageuploader.presentation.viewModel.PatientsViewModel

@Composable
fun MainNavigation(navController: NavHostController,startScreen: String)
{
    val routesNavigator = RoutesNavigator(navController)

   NavHost(navController=navController, startDestination = startScreen) {
       composable(route=NavRoutes.Login.route){
           LoginScreen(routesNavigator)
       }

       composable(route=NavRoutes.PatientsList.route){
           PatientScreen(routesNavigator)
       }

       composable(
           NavRoutes.PatientsDetails.route,
           arguments = listOf(navArgument("patientId"){
               type=NavType.IntType
           })){
           val patientsViewModel: PatientDetailsViewModel = hiltViewModel()
//           PatientDetails()
           PatientDetails(patientsViewModel.patientState.value,routesNavigator)
       }
   }
}