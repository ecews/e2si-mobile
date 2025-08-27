package org.ecews.e2si.features.e2si_forms.presentation.password_change.screens

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import org.ecews.e2si.core.navigations.AppScreen
import org.ecews.e2si.core.presentation.components.composables.AppCircularIcon
import org.ecews.e2si.core.presentation.components.composables.AppTextField
import org.ecews.e2si.core.presentation.components.composables.E2SIAppBar
import org.ecews.e2si.features.authentication.presentation.login.events.LoginPageEvent
import org.ecews.e2si.features.e2si_forms.presentation.password_change.events.ChangePasswordEvent
import org.ecews.e2si.features.e2si_forms.presentation.password_change.viewmodels.ChangePasswordVM
import org.ecews.e2si.features.e2si_forms.presentation.sidebar.viewmodels.SideDrawerVM


@Composable
fun ChangePasswordApp(navHostController: NavHostController){
    val changePasswordVM: ChangePasswordVM = hiltViewModel()
    val state = changePasswordVM.changePasswordVMState.value
    val context = LocalContext.current
    LaunchedEffect(key1 = context) {
        changePasswordVM.changePasswordEvents.collect { event ->
            when(event){
                ChangePasswordVM.ChangePasswordUIEvent.PasswordChange -> {
                    navHostController.popBackStack()
                    Toast.makeText(context, "Password changed successfully", Toast.LENGTH_LONG).show()
                }
            }
        }
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = MaterialTheme.colorScheme.surface)
            .padding(20.dp)
    ) {
        E2SIAppBar(
            navigationIcon = {
                AppCircularIcon(onClick = {
                    navHostController.popBackStack()
                }, icon = Icons.AutoMirrored.Filled.ArrowBack)
            },
            appBarText = "Change Password",
        )
        Spacer(modifier = Modifier.height(15.dp))
        Box (
            modifier = Modifier
                .padding(start = 20.dp, end = 20.dp)
                .fillMaxWidth()
                .height(75.dp)
        ){
            AppTextField(
                value = state.newPassword,
                label = "New Password",
                placeholder = "Enter new password",
                onValueChange = {
                    changePasswordVM.onEvent(ChangePasswordEvent.UpdateNewPassword(it))
                },
                trailingIcon = {
                    IconButton(
                        onClick = {
                            changePasswordVM.onEvent(ChangePasswordEvent.ShowPasswordClick(false))
                        }
                    ) {
                        val visibilityIcon =
                            if (state.showPassword) Icons.Filled.Visibility else Icons.Outlined.VisibilityOff
                        // Please provide localized description for accessibility services
                        val description = if (state.showPassword) "Show password" else "Hide password"
                        Icon(imageVector = visibilityIcon, contentDescription = description)
                    }
                },
                leadingIcon = {
                    Icon(imageVector = Icons.Outlined.Lock, contentDescription = null)
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password, imeAction = ImeAction.Go),
                errorStatus = false,
                visualTransformation = if (!state.showPassword) PasswordVisualTransformation() else VisualTransformation.None,
            )
        }
        Spacer(modifier = Modifier.height(15.dp))
        Box (
            modifier = Modifier
                .padding(start = 20.dp, end = 20.dp, top = 20.dp)
                .fillMaxWidth()
                .height(50.dp)
        ) {
            OutlinedButton(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.surface),
                shape = RoundedCornerShape(8.dp),
                onClick = {
                    changePasswordVM.onEvent(ChangePasswordEvent.ClickChangePassword)
                },
                border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary),
                colors = ButtonColors(
                    contentColor = MaterialTheme.colorScheme.surface,
                    containerColor = MaterialTheme.colorScheme.primary,
                    disabledContentColor = MaterialTheme.colorScheme.inverseOnSurface,
                    disabledContainerColor = MaterialTheme.colorScheme.onTertiaryContainer
                )
            ) {
                Text(text = "Change Password")
            }
        }
    }
}