package org.ecews.e2si.core.presentation.components.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTextField(
    value: String,
    label: String?,
    placeholder: String,
    onValueChange: (String) -> Unit,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    leadingIcon: @Composable (() -> Unit) ? = null,
    trailingIcon: @Composable (() -> Unit) ? = null,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    errorStatus: Boolean = false,
    isPassword: Boolean = false,
    maxLines: Int = 1
) {
    Column (
        modifier = Modifier//.background(Color.White)
    ) {
        if (label != null) {
            Text(text = label, style = TextStyle(
                fontWeight = FontWeight.ExtraBold, fontSize = 15.sp
            ))
        }
        Spacer(modifier = Modifier.padding(top = 4.dp, bottom = 4.dp))
        OutlinedTextField(
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.Transparent,
                unfocusedContainerColor = Color.Transparent,
                //unfocusedIndicatorColor = MaterialTheme.colorScheme.onSurface.copy(alpha = Con)
            ),
            value= value,
            onValueChange = onValueChange,
            placeholder = { Text(text = placeholder) },
            keyboardOptions = keyboardOptions,
            leadingIcon = leadingIcon,
            trailingIcon = trailingIcon,
            visualTransformation = visualTransformation,
            isError = errorStatus,
            singleLine = false,
            maxLines = maxLines,
            modifier = Modifier
                .background(
                    color = Color.Transparent
                )
                //.border(1.dp, Color.LightGray, shape = RoundedCornerShape(8.dp))
                .fillMaxWidth(),
            textStyle = LocalTextStyle.current.copy(textDecoration = TextDecoration.None),
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewAppTextFieldUsername() {
    AppTextField(
        value = "john",
        onValueChange = {  },
        label = "Username",
        placeholder = "Enter your username",
        leadingIcon = {
            Icon(imageVector = Icons.Outlined.Person, contentDescription = null)
        },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text, imeAction = ImeAction.Next),
    )
}