package org.ecews.e2si.features.e2si_forms.presentation.sidebar.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChangeCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.DrawerState
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import org.ecews.e2si.R
import org.ecews.e2si.core.navigations.AppScreen
import org.ecews.e2si.core.presentation.components.composables.AppCircularIcon
import org.ecews.e2si.core.utils.PageCall
import org.ecews.e2si.features.e2si_forms.presentation.sidebar.viewmodels.SideDrawerVM
import org.ecews.e2si.features.e2si_forms.presentation.specialist.viewmodels.SpecialHomeViewModel

@Composable
fun AppSideBarOne(
    navHostController: NavHostController,
    scope: CoroutineScope,
    drawerState: DrawerState,
    pageCall: String
){
    val sideDrawerVM: SideDrawerVM = hiltViewModel()
    val states = sideDrawerVM.sideDrawerVMState
    val context = LocalContext.current
    LaunchedEffect(key1 = context) {
        sideDrawerVM.sideDrawerEvents.collect { event ->
            when(event){
                SideDrawerVM.SideDrawerUIEvent.LogoutSuccessful -> navHostController.navigate(AppScreen.Auth)
            }
        }
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
        //.background(color = MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
        ) {
            Box(modifier = Modifier
                .align(Alignment.End)
                .padding(top = 20.dp, end = 20.dp)){
                AppCircularIcon(
                    onClick = {
                        scope.launch {
                            drawerState.close()
                        }
                    },
                    icon = Icons.Filled.Close
                )
            }
            ListItem(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 10.dp)
                    .background(color = Color.White),
                headlineContent = {
                    Text(text = states.value.userName, style = TextStyle(
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                    )
                },
                leadingContent = {
                    val firstLettersString = states.value.userName.split(" ")
                        .joinToString("") { it.first().toString().uppercase() }
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(40.dp)
                            .background(
                                color = MaterialTheme.colorScheme.primary,
                                shape = CircleShape
                            )
                    ) {
                        Text(
                            text = firstLettersString.uppercase(),
                            color = MaterialTheme.colorScheme.surface,
                            style = TextStyle(
                                fontWeight = FontWeight.Bold,
                                fontSize = 20.sp
                            )
                        )
                    }
                }
            )
            HorizontalDivider(Modifier.padding(bottom = 10.dp))

            ListItem(
                modifier = Modifier.clickable {
                    val route = AppScreen.Facility.ChangePassword
                    if(pageCall == PageCall.SPECIALIST) AppScreen.Specialist.ChangePassword
                    navHostController.navigate(route)
                },
                leadingContent = {
                    Icon(imageVector = Icons.Filled.ChangeCircle, contentDescription = "Change")
                },
                headlineContent = {
                    Text(text = "Change password", style = TextStyle(
                        fontWeight = FontWeight.Medium,
                        fontSize = 12.sp
                    )
                    )
                })

            Spacer(Modifier.height(500.dp))

            Column (
                verticalArrangement = Arrangement.Center
            ) {
                Box (
                    modifier = Modifier
                        .padding(start = 20.dp, end = 20.dp, bottom = 10.dp)
                        .size(width = 400.dp, height = 40.dp)
                ) {
                    OutlinedButton(
                        modifier = Modifier.fillMaxSize(),
                        shape = RoundedCornerShape(8.dp),
                        onClick = {
                            navHostController.navigate(AppScreen.Auth.route)
                        },
                        border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary)
                    ) {
                        Text(text = "Logout")
                    }
                }

                Box(
                    contentAlignment = Alignment.Center, // Center the content within the Box
                    modifier = Modifier.fillMaxWidth() // Fill the available space to ensure center alignment
                ) {
                    Text(
                        text = "v1.0",
                        style = TextStyle(
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            color = MaterialTheme.colorScheme.primary,
                            shadow = Shadow(
                                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.3f),
                                offset = Offset(2f, 2f),
                                blurRadius = 4f
                            )
                        )
                    )
                }

                Box{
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

        }
    }
}