package com.metadent.metadentpatientimageuploader

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.metadent.metadentpatientimageuploader.navigation.MainNavigation
import com.metadent.metadentpatientimageuploader.presentation.viewModel.MainViewModel
import com.metadent.metadentpatientimageuploader.ui.theme.MetadentPatientImageUploaderTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    val viewModel by viewModels<MainViewModel>()

    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MetadentPatientImageUploaderTheme {
                val screen = viewModel.startScreen
                val navController = rememberNavController()
                Scaffold(modifier = Modifier.fillMaxSize())
                {
                    MainNavigation(navController=navController, startScreen = screen)
                }
            }
        }
    }
}

class RoutesNavigator(private  val navHostController: NavHostController){
    fun navigateTo(route:String){
        navHostController.navigate(route)
    }

    fun navigateUp(){
        navHostController.popBackStack()
    }
}