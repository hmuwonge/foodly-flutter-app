package com.metadent.metadentpatientimageuploader.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.metadent.metadentpatientimageuploader.R
import com.metadent.metadentpatientimageuploader.ui.theme.ButtonBgOne
import com.metadent.metadentpatientimageuploader.ui.theme.inputBg
import com.metadent.metadentpatientimageuploader.ui.theme.primary

@Composable
fun HeadingText(value: String){
  Text(
      text = value,
      modifier=Modifier.fillMaxWidth()
          .heightIn(min=20.dp),
      style=TextStyle(fontSize = 30.sp, fontWeight = FontWeight.Normal, fontStyle = FontStyle.Normal),
      color= MaterialTheme.colorScheme.primary,
      textAlign=TextAlign.Start
  )
}

@Composable
fun TextDescription(value: String){
    Spacer(modifier = Modifier.height(10.dp))
    Text(
        text = value,
        fontSize = 15.sp,
        fontWeight = FontWeight(300),
        color = MaterialTheme.colorScheme.primary
    )
}

@Composable
fun MOutlinedTextField(
    painterResource: Painter,
    labelValue:String,
    textValue: String,
    isError: Boolean=false,
    onValueChange:(String)->Unit,
    placeholder: @Composable (() -> Unit?)? =null,
    keyboardOptions: KeyboardOptions=KeyboardOptions.Default
){
    OutlinedTextField(
        modifier =
        Modifier
            .fillMaxWidth()
            .height(70.dp)
            .clip(RoundedCornerShape(1.dp)),
        label = { Text(text = labelValue) },
        value = textValue,
        shape = RoundedCornerShape(8.dp),
        placeholder = { placeholder },
        colors =
        OutlinedTextFieldDefaults.colors(
            cursorColor = ButtonBgOne,
            focusedBorderColor = primary,
            unfocusedBorderColor = Color.Transparent,
            focusedLabelColor = primary,
            unfocusedContainerColor = inputBg
        ),
        keyboardOptions = keyboardOptions,
        onValueChange = onValueChange,
        isError = isError,
        leadingIcon = {
            Icon(
                modifier = Modifier.size(20.dp),
                painter = painterResource,
                contentDescription = "profile icon",
            )
        },
    )
}

@Composable
fun CustomOutlinedPasswordTextField(
    passwordState: String,
    onValueChange: (String) -> Unit,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    isError: Boolean = false,
    passwordVisible: Boolean,
    onPasswordVisibilityChange: (Boolean) -> Unit,
) {
    val passwordVisibility =
        remember {
            mutableStateOf(false)
        }

    OutlinedTextField(
        modifier =
        Modifier
            .fillMaxWidth()
            .height(70.dp)
            .clip(RoundedCornerShape(1.dp)),
        label = { Text(text = "Password") },
        value = passwordState,
        shape = RoundedCornerShape(8.dp),
        colors =
        OutlinedTextFieldDefaults.colors(
            cursorColor = ButtonBgOne,
            focusedBorderColor = primary,
            unfocusedBorderColor = Color.Transparent,
            unfocusedContainerColor = inputBg,
            focusedLabelColor = primary,
        ),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
        onValueChange = onValueChange,
        isError = isError,
        leadingIcon = {
            Icon(
                modifier = Modifier.size(20.dp),
                painter = painterResource(id = R.drawable.lock),
                contentDescription = "profile icon",
            )
        },
        trailingIcon = {
            val iconImage =
                if (passwordVisible) {
                    Icons.Filled.Visibility
                } else {
                    Icons.Filled.VisibilityOff
                }

            val description =
                if (passwordVisible) {
                    "Hide Password"
                } else {
                    "Show password"
                }

            IconButton(onClick = {
                onPasswordVisibilityChange(!passwordVisible)
            }) {
                Icon(imageVector = iconImage, contentDescription = description)
            }
        },
        visualTransformation =
        if (passwordVisible) {
            VisualTransformation.None
        } else {
            PasswordVisualTransformation()
        },
    )
}

@Composable
fun BtnText(
    value: String,
    clickAction: ()->Unit,
    modifier: Modifier = Modifier,
){
    TextButton(
        modifier = modifier,
        contentPadding = PaddingValues(),
        colors = ButtonDefaults.buttonColors(ButtonBgOne),
        shape = RoundedCornerShape(12),
        onClick = {clickAction.invoke()}
    ) {
        Text(text = value,modifier=Modifier.padding(10.dp))
    }
}

@Preview
@Composable
fun PreviewAll(){
    BtnText(value = "Test upload", clickAction = {})
}

@Composable
fun RoundedIconButton(
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    tint: Color = MaterialTheme.colorScheme.primary,
    contentDescription: String? = null,
) {
    IconButton(
        onClick = onClick,
        modifier =
        Modifier
            .background(colorResource(id = R.color.socialButtonBgColor), shape = CircleShape)
            .padding(horizontal = 2.dp)
            .padding(vertical = 2.dp)
            .size(50.dp),
    ) {
        Icon(
            imageVector = icon,
            tint = tint,
            contentDescription = contentDescription,
            modifier = Modifier.size(20.dp),
        )
    }
//    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppBar(
    title: String?,
    icon: ImageVector?,
    iconClickAction: () -> Unit?,
) {
    TopAppBar(
        modifier = Modifier
            .padding(horizontal = 10.dp)
            .background(color = Color.Transparent)
        ,
        colors =
        TopAppBarDefaults.topAppBarColors(
            containerColor = Color.Transparent,
                titleContentColor = primary,
        ),
        navigationIcon = {
            if (icon != null) {
                RoundedIconButton(
                    modifier = Modifier.padding(2.dp),
                    icon = icon,
                    onClick = { iconClickAction.invoke() },
                    contentDescription = "Add to favorites",
                )
            }
        },

        title = {
            if (title != null) {
                Text(title)
            }
        },
    )
}

@Composable
fun CustomTextField(
    painterResource: Painter,
    labelValue: String,
) {
    val text =
        remember {
            mutableStateOf("")
        }

    TextField(
        modifier =
        Modifier
            .fillMaxWidth()
            .height(60.dp)
            .clip(RoundedCornerShape(1.dp)),
        label = { Text(text = labelValue) },
        value = text.value,
        shape = RoundedCornerShape(14.dp),
        colors =

        TextFieldDefaults.colors(
            cursorColor = MaterialTheme.colorScheme.primary,
            focusedTextColor = MaterialTheme.colorScheme.primary,
            unfocusedTextColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent, // removes unfocused bottom bordr colore
            focusedIndicatorColor = Color.Transparent, // removes focused bottom bordr colore
            focusedLabelColor = primary,
            unfocusedContainerColor = inputBg,
        ),

        keyboardOptions = KeyboardOptions.Default,
        onValueChange = {
            text.value = it
        },
        leadingIcon = {
            Icon(
                modifier = Modifier.size(20.dp),
                painter = painterResource,
                contentDescription = "profile icon",
            )
        },
    )
}