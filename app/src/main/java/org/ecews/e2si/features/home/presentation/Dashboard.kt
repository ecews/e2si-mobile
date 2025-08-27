package org.ecews.e2si.features.home.presentation


import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp


@Composable
fun DashboardPage() {
    Column(modifier = Modifier.fillMaxSize()) {
        Text(text = "Dashboard Works ...", fontSize = 40.sp, fontWeight = FontWeight.ExtraBold)
    }
}

@Composable
fun SettingPage() {
    Column(modifier = Modifier.fillMaxSize()) {
        Text(text = "Setting Page ...", fontSize = 40.sp, fontWeight = FontWeight.ExtraBold)
    }
}