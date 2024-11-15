package com.metadent.metadentpatientimageuploader.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.metadent.metadentpatientimageuploader.RoutesNavigator
import com.metadent.metadentpatientimageuploader.presentation.PatientScreen
import com.metadent.metadentpatientimageuploader.presentation.auth.LoginScreen

@Composable
fun MainNavigation(navController: NavHostController,startScreen: String)
{
    val routesNavigator = RoutesNavigator(navController)

   NavHost(navController=navController, startDestination = startScreen) {
       composable(route=NavRoutes.Login.route){
           LoginScreen(routesNavigator)
       }

       composable(route=NavRoutes.PatientsList.route){
           PatientScreen()
       }
   }
}