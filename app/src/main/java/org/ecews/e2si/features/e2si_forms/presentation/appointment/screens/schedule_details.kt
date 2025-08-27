package org.ecews.e2si.features.e2si_forms.presentation.appointment.screens

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.ecews.e2si.core.presentation.components.composables.AppCircularIcon
import org.ecews.e2si.core.presentation.components.composables.E2SIAppBar
import org.ecews.e2si.features.e2si_forms.presentation.patient.screens.PatientBioData
import org.ecews.e2si.ui.theme.E2SITheme

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun ScheduleDetails(){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = MaterialTheme.colorScheme.surface),
        //contentPadding = paddingValues
    ) {
        Column (modifier = Modifier.padding(top=20.dp, start = 20.dp, end=20.dp)) {
            E2SIAppBar(
                navigationIcon = {
                    AppCircularIcon(onClick = {

                    }, icon = Icons.AutoMirrored.Filled.ArrowBack)
                },
                appBarText = "Schedule Details",
            )
            // PatientBioData()
        }
    }
}

@Preview
@Composable
private fun PreviewScheduleDetails() {
    E2SITheme {
        ScheduleDetails()
    }
}