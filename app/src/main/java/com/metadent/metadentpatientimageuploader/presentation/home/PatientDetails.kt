package com.metadent.metadentpatientimageuploader.presentation.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.KeyboardArrowLeft
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.metadent.metadentpatientimageuploader.RoutesNavigator
import com.metadent.metadentpatientimageuploader.components.AppBar
import com.metadent.metadentpatientimageuploader.components.BtnText
import com.metadent.metadentpatientimageuploader.data.remote.response.Patient


@Composable
fun PatientDetails(patient: Patient?,navController: RoutesNavigator){
//fun PatientDetails(){
    Scaffold(  topBar = {
        if (patient != null) {
            AppBar(
//                title = "ffff",
                title = "${patient.firstName} ${patient.middleName} ${patient.lastName}",
                icon = Icons.AutoMirrored.Outlined.KeyboardArrowLeft,
                iconClickAction = {navController.navigateUp()}
//                iconClickAction={}
            )
        }
    }) { contentPadding ->
        Box(
            Modifier.padding(contentPadding).fillMaxSize()
        ){
            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(16.dp)
            ) {
                Row(
                    horizontalArrangement = Arrangement.Absolute.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    BtnText(value = "Upload Image", clickAction = {})
                    BtnText(value = "Upload Doc", clickAction = {})
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun PreviewDetails(){
//    PatientDetails(
//    )
}