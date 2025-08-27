package org.ecews.e2si.core.navigations

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun RootNavGraph(){
    val isLoggedIn: Boolean = false
    val isSpecialist: Boolean = false

    val navHostController = rememberNavController()
    NavHost(
        navController = navHostController,
        startDestination = if(isLoggedIn) {
            println("Is logged in user a specialist ****** $isSpecialist")
            if (isSpecialist){
                AppScreen.Specialist.route
            }else{
                AppScreen.Facility.route
            }
        } else {
            AppScreen.Auth.route
        }
    ){
        authNavGraph(navHostController)
        facilityNavGraph(navHostController)
        specialistNavGraph(navHostController)
    }
}