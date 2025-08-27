package org.ecews.e2si.core.presentation.components.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import org.ecews.e2si.features.home.presentation.components.bottom_navigation.BottomBarSpecialist
import org.ecews.e2si.ui.theme.E2SITheme

@Composable
fun BottomBar(navHostController: NavHostController) {
    val screens = listOf(
        BottomBarSpecialist.Persons,
        BottomBarSpecialist.Home,
        BottomBarSpecialist.Records
    )

    val navBackStackEntry by navHostController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        modifier = Modifier/*.background(
            color = MaterialTheme.colorScheme.surface)*/
            //.height(60.dp)
            //.fillMaxSize()
    ) {
        screens.forEach{screen ->
            AddItem(
                screen = screen,
                currentDestination = currentDestination ,
                navHostController = navHostController
            )
        }
    }
}

@Composable
fun RowScope.AddItem(
    screen: BottomBarSpecialist,
    currentDestination: NavDestination?,
    navHostController: NavHostController
) {
    NavigationBarItem(
        label = { Text(text = screen.title, style = TextStyle(
            fontWeight = FontWeight.Medium
        ))},
        onClick = {
            navHostController.navigate(screen.route){
                popUpTo(navHostController.graph.findStartDestination().id){saveState=true}
                launchSingleTop = true
                restoreState = true
            }
        },
        icon = { Icon(imageVector = screen.icon, contentDescription = null) },
        selected = currentDestination?.hierarchy?.any {
            it.route == screen.route
        } == true,
        colors = NavigationBarItemDefaults.colors(
            selectedIconColor = MaterialTheme.colorScheme.primary,
            selectedTextColor = MaterialTheme.colorScheme.primary,
            indicatorColor = MaterialTheme.colorScheme.primary,

            )
    )
}

@Preview
@Composable
private fun PreviewBottomBar() {
    val navController = rememberNavController()
    E2SITheme {
        BottomBar(navHostController = navController)
    }
}