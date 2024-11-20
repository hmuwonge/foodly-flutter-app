package com.metadent.metadentpatientimageuploader.presentation.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.outlined.KeyboardArrowLeft
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.metadent.metadentpatientimageuploader.R
import com.metadent.metadentpatientimageuploader.RoutesNavigator
import com.metadent.metadentpatientimageuploader.common.UiEvents
import com.metadent.metadentpatientimageuploader.components.AppBar
import com.metadent.metadentpatientimageuploader.components.BtnText
import com.metadent.metadentpatientimageuploader.components.CustomOutlinedPasswordTextField
import com.metadent.metadentpatientimageuploader.components.HeadingText
import com.metadent.metadentpatientimageuploader.components.MOutlinedTextField
import com.metadent.metadentpatientimageuploader.presentation.viewModel.LoginViewModel
import com.metadent.metadentpatientimageuploader.ui.theme.TextColorBold
import com.metadent.metadentpatientimageuploader.ui.theme.TextColorOne
import com.metadent.metadentpatientimageuploader.ui.theme.primary


@Composable
fun LoginScreen(
    navController: RoutesNavigator,
    viewModel: LoginViewModel = hiltViewModel(),
    ){

    val emailState = viewModel.emailState.value
    val passwordState = viewModel.passwordState.value
    val loginState = viewModel.loginState.value

    val snackbarHostState =
        remember {
            SnackbarHostState()
        }
    var passwordVisible by rememberSaveable {
        mutableStateOf(false)
    }

    LaunchedEffect(key1 = viewModel.eventFlow) {
        viewModel.eventFlow.collect { event ->
            when (event) {
                is UiEvents.SnackBarEvents -> {
                    snackbarHostState.showSnackbar(
                        message = event.message,
                        duration = SnackbarDuration.Short
                    )
                }
                is UiEvents.NavigationEvent -> {
                    // Handle navigation event
                    navController.navigateTo(event.route)
                }
            }
        }
    }

    Scaffold(
        topBar = {

        },
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState,
                modifier = Modifier
                    .fillMaxWidth()
            )
        },

    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .fillMaxWidth()
                .padding(innerPadding),
        ) {
            Column(
                modifier =
                Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp, vertical = 20.dp),
                verticalArrangement = Arrangement.SpaceBetween,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                HeadingText("Metadent Patient Document Manager")
            if (loginState.isLoading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally), color = primary)
            }

                Column(
                modifier =
                Modifier
                    .fillMaxSize(),
            ) {


                Row(
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.Bottom,
                    modifier =
                    Modifier
                        .padding(vertical = 30.dp, horizontal = 10.dp),
                ) {

                    Text(
                        text = stringResource(id = R.string.sign_in),
                        fontSize = 25.sp,
                        fontWeight = FontWeight(700),
                        color = TextColorBold,
                    )
                }

                Column(
                    modifier =
                    Modifier.fillMaxWidth()
                        .padding(10.dp),
                ) {
                    Text(
                        text = "Welcome back, please sign in to continue to your account",
                        fontSize = 12.sp,
                        fontWeight = FontWeight(500),
                        color = TextColorOne,
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    MOutlinedTextField(
                        painterResource = painterResource(id = R.drawable.email),
                        labelValue = "Email",
                        placeholder = { Text(text = "email") },
                        keyboardOptions =
                        KeyboardOptions(
                            keyboardType = KeyboardType.Text,
                        ),
                        onValueChange = { viewModel.setEmail(it) },
                        textValue = emailState.text,
                        isError = emailState.error != null,
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    // password field
                    CustomOutlinedPasswordTextField(
                        passwordVisible = passwordVisible,
                        onValueChange = { viewModel.setPassword(it) },
                        onPasswordVisibilityChange = { isVisible ->
                            passwordVisible = isVisible
                        },
                        passwordState = passwordState.text,
                    )

                    Spacer(modifier = Modifier.height(10.dp))
                    BtnText(value = "Login", clickAction = { viewModel.signUpUser()

                    }, modifier = Modifier.fillMaxWidth().height(60.dp))
                }
            }
        }
        }
    }
}


