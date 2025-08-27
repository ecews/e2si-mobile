package org.ecews.e2si.features.authentication.presentation.login.screens

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.ui.Alignment
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import org.ecews.e2si.R
import org.ecews.e2si.core.navigations.AppScreen
import org.ecews.e2si.core.navigations.Screens
import org.ecews.e2si.core.presentation.components.composables.AppTextField
import org.ecews.e2si.features.authentication.presentation.login.events.LoginPageEvent
import org.ecews.e2si.features.authentication.presentation.login.state.LoginPageState
import org.ecews.e2si.features.authentication.presentation.login.viewmodels.LoginPageViewModel
import org.ecews.e2si.ui.theme.E2SITheme

@Composable
fun LoginScreen(navController: NavController){
    val loginPageViewModel: LoginPageViewModel = hiltViewModel()
    val state = loginPageViewModel.loginPageState.value
    //val scope = rememberCoroutineScope()
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(key1 = context){
        loginPageViewModel.validationEvents.collect { event ->
            when(event) {
                is LoginPageViewModel.LoginUIEvent.NavigateToFacilityHome -> {
                    navController.navigate(AppScreen.Facility.FacilityHome.route)
                }
                is LoginPageViewModel.LoginUIEvent.NavigateToSpecialistHome -> {
                    navController.navigate(AppScreen.Specialist.SpecialistHome.route)
                }

                is LoginPageViewModel.LoginUIEvent.LoginError -> {
                    Toast.makeText(context, event.errorMessage, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
    Column (
        modifier = Modifier
            .fillMaxSize()
    ) {
        LoginScreenHeader()
        Username(loginPageViewModel, state)
        Spacer(modifier = Modifier.padding(top = 10.dp))
        PasswordField(loginPageViewModel, state)
        LoginButton(loginPageViewModel)
        BrandingLogo(loginPageViewModel)
        // AccessButton()
    }
}

@Composable
fun LoginScreenHeader (){
    Box (
    ) {
        Image(
            painter = painterResource(id = R.drawable.top_left_side_pattern),
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier.size(width = 100.dp, height = 300.dp)
        )
        Column {
            Box (
                modifier = Modifier.padding(top = 60.dp, start = 20.dp)
            ) {
                Text(text = "E2SI", style = TextStyle(
                    fontWeight = FontWeight.Bold,
                    fontSize = 40.sp
                ))
            }
            Box(modifier = Modifier.padding(top = 110.dp, start = 20.dp)){
                Column {
                    Text(text = "Hello", style = TextStyle(
                        color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold, fontSize = 25.sp
                    ))
                    Spacer(modifier = Modifier.size(5.dp))
                    Text(text = "Login to continue", style = TextStyle(
                        fontWeight = FontWeight.Bold, fontSize = 20.sp
                    ))
                }
            }
        }
    }
}

@Composable
fun Username(loginPageViewModel: LoginPageViewModel, state: LoginPageState){
   Box (
       modifier = Modifier
           .padding(start = 20.dp, end = 20.dp)
           .fillMaxWidth()
           .height(75.dp)
   ) {
       AppTextField(
           value = state.username,
           label = "Username",
           placeholder = "Input username",
           onValueChange = {loginPageViewModel.onEvent(LoginPageEvent.UserNameChanged(it))},
           leadingIcon = {
               Icon(imageVector = Icons.Outlined.Person, contentDescription = null)
           },
           keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text, imeAction = ImeAction.Go),
           errorStatus = false
       )
   }
}

@Composable
fun LoginButton (
    loginPageViewModel: LoginPageViewModel,
){
    val loading = loginPageViewModel.loginPageState.value.loading
    Box (
        modifier = Modifier
            .padding(start = 20.dp, end = 20.dp, top = 20.dp)
            .fillMaxWidth()
            .height(50.dp)
    ) {
        OutlinedButton(
            modifier = Modifier
                .fillMaxSize().background(MaterialTheme.colorScheme.surface),
            shape = RoundedCornerShape(8.dp),
            onClick = {

               loginPageViewModel.onEvent(LoginPageEvent.LogIntButtonClicked)
            },
            border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary),
            colors = ButtonColors(
                contentColor = MaterialTheme.colorScheme.surface,
                containerColor = MaterialTheme.colorScheme.primary,
                disabledContentColor = MaterialTheme.colorScheme.inverseOnSurface,
                disabledContainerColor = MaterialTheme.colorScheme.onTertiaryContainer
            ),
            enabled = !loading
        ) {
            if(loading){
                CircularProgressIndicator(
                    color = MaterialTheme.colorScheme.onPrimary,
                    trackColor = MaterialTheme.colorScheme.onSurface,
                    strokeWidth = 3.dp,
                    modifier = Modifier.size(24.dp) // Adjust size as needed
                )
            }else {
                Text(text = "Login")
            }

        }
    }
}

@Composable
fun AccessButton (loginPageViewModel: LoginPageViewModel){
    Box (
        modifier = Modifier
            .padding(start = 20.dp, end = 20.dp, top = 130.dp)
            .fillMaxWidth()
            .height(50.dp)
    ) {
        OutlinedButton(
            modifier = Modifier.fillMaxSize(),
            shape = RoundedCornerShape(8.dp),
            onClick = { /*TODO*/ },
            border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary)
        ) {
            Text(text = "Request for access")
        }
    }
}

@Composable
fun PasswordField (loginPageViewModel: LoginPageViewModel, state: LoginPageState){
    Box (
        modifier = Modifier
            .padding(start = 20.dp, end = 20.dp)
            .fillMaxWidth()
            .height(75.dp)
    ){
        AppTextField(
            value = state.password,
            label = "Password",
            placeholder = "Input password",
            onValueChange = {
                loginPageViewModel.onEvent(LoginPageEvent.PasswordChanged(it))
            },
            trailingIcon = {
                IconButton(
                    onClick = {
                        loginPageViewModel.onEvent(LoginPageEvent.ShowPasswordClick(false))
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

}

@Composable
fun BrandingLogo (loginPageViewModel: LoginPageViewModel) {
    Box(modifier = Modifier.fillMaxSize()) {
        Box (
            modifier = Modifier.fillMaxSize()
        ) {
            Image(
                painter = painterResource(id = R.drawable.bottom_right_side_pattern_upper),
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .size(width = 350.dp, height = 200.dp)
                    .align(Alignment.BottomEnd)
                    .padding(top = 5.dp, end = 0.dp)
            )
        }

        Box {
            Image(
                painter = painterResource(id = R.drawable.bottom_right_side_pattern_lower),
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .size(width = 250.dp, height = 300.dp)
                    .align(Alignment.BottomCenter)

            )
        }

        AccessButton(loginPageViewModel)
        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(16.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = R.drawable.pepfar_logo),
                contentDescription = "PEPFAR",
                modifier = Modifier.size(50.dp),
                contentScale = ContentScale.Fit
            )
            Spacer(modifier = Modifier.width(16.dp))
            Image(
                painter = painterResource(id = R.drawable.usaid_logo),
                contentDescription = "USAID",
                modifier = Modifier.size(50.dp),
                contentScale = ContentScale.Fit
            )
            Spacer(modifier = Modifier.width(16.dp))
            Image(
                painter = painterResource(id = R.drawable.ecews_logo),
                contentDescription = "ECEWS",
                modifier = Modifier.size(50.dp),
                contentScale = ContentScale.Fit
            )
            Spacer(modifier = Modifier.width(16.dp))
            Image(
                painter = painterResource(id = R.drawable.gon_logo),
                contentDescription = "GON",
                modifier = Modifier.size(50.dp),
                contentScale = ContentScale.Fit
            )
        }
    }
}



@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewLoginScreen () {
    val navController = rememberNavController()
    E2SITheme() {
        LoginScreen(navController)
    }
}