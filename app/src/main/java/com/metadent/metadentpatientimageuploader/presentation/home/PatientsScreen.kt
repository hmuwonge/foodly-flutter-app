package com.metadent.metadentpatientimageuploader.presentation.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.outlined.List
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.metadent.metadentpatientimageuploader.R
import com.metadent.metadentpatientimageuploader.RoutesNavigator
import com.metadent.metadentpatientimageuploader.components.AppBar
import com.metadent.metadentpatientimageuploader.components.CustomTextField
import com.metadent.metadentpatientimageuploader.data.remote.response.Patient
import com.metadent.metadentpatientimageuploader.presentation.viewModel.PatientsViewModel
import com.metadent.metadentpatientimageuploader.ui.theme.TextColorBold
import com.metadent.metadentpatientimageuploader.ui.theme.TextColorOne
import com.metadent.metadentpatientimageuploader.ui.theme.inputBg

@Composable
fun PatientScreen(navController: RoutesNavigator){
    val viewModel: PatientsViewModel= hiltViewModel()

    val patientState =viewModel.loadingState.value
    val patientsList = viewModel.patientsListState.value

    val lazyState = rememberLazyListState()
    val scope = rememberCoroutineScope()

    LaunchedEffect(key1=true) {
        if (patientsList.isEmpty()){
            viewModel.getPatientsData()
        }

    }

    Scaffold(
        topBar = {
        }
    ) {contentPadding->
        Box(modifier = Modifier.fillMaxWidth().padding(contentPadding)) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(15.dp)
            ) {

//                item {
                    CustomTextField(painterResource(id = R.drawable.search), "Search patient name")
//                }
                Spacer(Modifier.height(10.dp))
                if (patientState.isLoading) {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
                }
                if (patientsList.isNotEmpty() && !patientState.isLoading) {
                    LazyColumn(
                        state = lazyState,

                    ) {
                        item {
                            ListView(patientsList, navController)
                        }
                    }
                }else{
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("No Data found")
                    }
                }
            }

        }

    }
}

@Composable
fun ListView(list: List<Patient>, navController: RoutesNavigator) {

    Column(
        verticalArrangement = Arrangement.spacedBy(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        list.withIndex().forEach { (index, item) ->
            Box(
                modifier =Modifier
                    .clickable { navController.navigateTo("patients/${item.id}") }
                    .height(60.dp)
                    .background(color = inputBg, shape = RoundedCornerShape(10.dp)),
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.padding(8.dp).fillMaxWidth(),
                ) {
                    Column {
                        Text(
                            text =
                            buildAnnotatedString {
                                withStyle(
                                    style =
                                    SpanStyle(
                                        color = TextColorOne,
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight(400),
                                    ),
                                ) {
                                    append("Name")
                                }
                                append(":")
                                withStyle(
                                    style =
                                    SpanStyle(
                                        color = TextColorBold,
                                        fontWeight = FontWeight(300),
                                        fontSize = 13.sp,
                                    ),
                                ) {
                                    append(item.firstName)
                                }

                                append(" ")
                                withStyle(
                                    style =
                                    SpanStyle(
                                        color = TextColorBold,
                                        fontWeight = FontWeight(300),
                                        fontSize = 13.sp,
                                    ),
                                ) {
                                    append(item.lastName)
                                }
                            },
                            fontFamily = FontFamily.SansSerif,
                            textAlign = TextAlign.Start,
                            color = TextColorBold,
                        )

                        Text(
                            text =
                            buildAnnotatedString {
                                withStyle(
                                    style =
                                    SpanStyle(
                                        color = TextColorOne,
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight(400),
                                    ),
                                ) {
                                    append("Email")
                                }
                                append(":")
                                withStyle(
                                    style =
                                    SpanStyle(
                                        color = TextColorBold,
                                        fontWeight = FontWeight(300),
                                        fontSize = 13.sp,
                                    ),
                                ) {
                                    append(item.patientPhone)
                                }

                            },
                            fontFamily = FontFamily.SansSerif,
                            textAlign = TextAlign.Start,
                            color = TextColorBold,
                        )
                    }
                }


            }

        }
    }

}
