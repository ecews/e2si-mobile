package org.ecews.e2si.features.home.presentation.components.bottom_navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.outlined.FileOpen
import androidx.compose.ui.graphics.vector.ImageVector
import org.ecews.e2si.core.navigations.AppScreen

sealed class BottomBarSpecialist(
    val route: Any,
    val title: String,
    val icon: ImageVector
) {
    data object Persons : BottomBarSpecialist(route =AppScreen.Specialist.SearchSpecialist, title ="Patients", icon = Icons.Filled.Person)
    data object Home : BottomBarSpecialist(route =AppScreen.Specialist.SpecialistHome, title ="Home", icon = Icons.Default.Home)
    data object Records : BottomBarSpecialist(route =AppScreen.Specialist.Records, title ="Records", icon = Icons.Outlined.FileOpen)
}
