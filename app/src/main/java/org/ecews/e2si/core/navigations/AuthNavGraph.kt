package org.ecews.e2si.core.navigations

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import org.ecews.e2si.features.authentication.presentation.login.screens.LoginScreen

fun NavGraphBuilder.authNavGraph(
    navHostController: NavHostController
) {
    navigation(
        route = AppScreen.Auth.route,
        startDestination = AppScreen.Auth.Login.route
    ) {
        composable(route = AppScreen.Auth.Login.route){
            LoginScreen(navController = navHostController)
        }
        composable(route = AppScreen.Auth.AccessRequest.route){
            Column {
                Text(text = "Requesting for access")
            }
        }
    }
}