package org.ecews.e2si.features.home.presentation.components.bottom_navigation

import android.annotation.SuppressLint
import android.util.Log
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DataSaverOn
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.filled.Vaccines
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState


@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppHomeNavBar(navController: NavController) {

   /* val items = listOf(
        NavigationItem.Home,
        NavigationItem.Vaccination,
        NavigationItem.Stock,
        NavigationItem.Setting
    )
    val TAG = AccountViewModel::class.simpleName

    Scaffold (
        bottomBar = {
            NavigationBar (
                containerColor = MaterialTheme.colorScheme.background
            ) {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route

                items.forEach {
                    NavigationBarItem(
                        selected = currentRoute == it.route,
                        onClick = {
                           if (currentRoute != it.route){
                               navController.graph?.startDestinationRoute?.let {
                                   navController.popBackStack(it, true)
                               }

                               Log.d(TAG, "**** HOME ROUTE CLICKED ${it.route}")
                           }
                        },
                        icon = {
                            Icon(imageVector = it.icon, contentDescription = null)
                        },
                        label = {
                            Text(text = it.label)
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MaterialTheme.colorScheme.primary,
                            selectedTextColor = Color.Black,
                            indicatorColor = Color.White,

                        )
                    )
                }
            }
        },

    )  {

    }*/
}

@Composable
fun AppAnimatedNavBar(navController: NavHostController) {
    /*var selectedIndex by remember {
        mutableStateOf(0)
    }
    val items = listOf(
        NavigationItem.Home,
        NavigationItem.Vaccination,
        NavigationItem.Stock,
        NavigationItem.Setting
    )
    val TAG = AccountViewModel::class.simpleName
    
    AnimatedNavigationBar(
        selectedIndex = selectedIndex,
        modifier = Modifier.height(70.dp).background(MaterialTheme.colorScheme.background),
        cornerRadius = shapeCornerRadius(cornerRadius = 2.dp),
        ballAnimation = Parabolic(tween(300)),
        indentAnimation = Height(tween(300)),
        ballColor = MaterialTheme.colorScheme.primary,
        barColor = MaterialTheme.colorScheme.primary,

    ) {

        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = navBackStackEntry?.destination?.route

        items.forEach {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .noRippleClickable {
                       selectedIndex = items.indexOf(it)
                        navController.navigate(it.route) {
                            popUpTo(navController.graph.findStartDestination().id)
                            launchSingleTop = true
                        }
                    },
                contentAlignment = Alignment.Center
            ){
                Icon(
                    imageVector = it.icon,
                    modifier = Modifier.size(26.dp),
                    contentDescription = null,
                    tint = if(currentRoute == it.route) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.inversePrimary,
                )
            }
        }
        
    }*/
}

sealed class NavigationItem(var route: String, var label: String, var icon: ImageVector) {
    data object Home : NavigationItem("home", "Home", Icons.Default.Home)
    data object Vaccination : NavigationItem("synchronization", "SyncScreen", Icons.Default.DataSaverOn)
    data object Stock : NavigationItem("login", "Stock", Icons.Default.Storefront)
    data object Setting : NavigationItem("home", "Setting", Icons.Default.Settings)
}