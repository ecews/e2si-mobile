package org.ecews.e2si.features.e2si_forms.presentation.patient.screens

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import org.ecews.e2si.features.e2si_forms.data.remote.dto.PatientResponse
import org.ecews.e2si.features.e2si_forms.presentation.patient.events.PatientBioDataEvents
import org.ecews.e2si.features.e2si_forms.presentation.patient.viewmodels.PatientBioDataViewModel
import org.ecews.e2si.ui.theme.E2SITheme
import javax.inject.Inject

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun PatientBioData(patientId: String){
    val patientBioDataViewModel: PatientBioDataViewModel = hiltViewModel()
    val states = patientBioDataViewModel.patientBDState.value

    LaunchedEffect(patientId) {
        patientBioDataViewModel.getPatientProfile(patientId)
        //appointmentViewModel.getSpecializations()
    }
    Surface (
        shadowElevation = 0.2.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = MaterialTheme.colorScheme.surface,
                    shape = RoundedCornerShape(8.dp)
                )
                .padding(10.dp),
        ) {
            Row (
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(15.dp)
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(35.dp) // Set the size of the circle
                        .background(
                            color = MaterialTheme.colorScheme.primary,
                            shape = CircleShape
                        ) // Apply a circular background
                ) {
                    Text(
                        text = if (states.patient?.surname.isNullOrEmpty() || states.patient?.firstName.isNullOrEmpty()) {
                            "..."  // Placeholder text while data is loading
                        } else {
                            "${states.patient?.surname?.get(0)}${states.patient?.firstName?.get(0)}"
                        },
                        color = MaterialTheme.colorScheme.surface,
                        style = TextStyle(
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp
                        )
                    )
                }
                Box(modifier = Modifier
                    .width(260.dp)
                    .padding(top = 12.dp)){
                    val initials = if (!states.patient?.surname.isNullOrEmpty() && !states.patient?.firstName.isNullOrEmpty()) {
                        "${states.patient?.surname?.get(0)}${states.patient?.firstName?.get(0)}"
                    } else null
                    if (initials != null) {
                        Text(
                            text = "${states.patient?.surname} ${states.patient?.firstName}",
                            style = TextStyle(
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }else {
                        BlinkingLoadingText("Loading...")
                    }
                }
                Spacer(modifier = Modifier.weight(1f))
                if (!states.openAndClose){
                    Box(
                        modifier = Modifier.padding(top = 0.dp),
                    ){
                        IconButton(onClick = {
                            patientBioDataViewModel.onEvent(PatientBioDataEvents.OpenAndCloseDetail(true))
                        }) {
                            Icon(
                                modifier = Modifier
                                    .size(30.dp),
                                imageVector = Icons.Default.KeyboardArrowDown,
                                contentDescription = "",
                            )
                        }
                    }
                }else{
                    Box(modifier = Modifier.padding(top = 0.dp)){
                        IconButton(onClick = {
                            patientBioDataViewModel.onEvent(
                                PatientBioDataEvents.OpenAndCloseDetail(
                                    false
                                )
                            )
                        }) {
                            Icon(
                                modifier = Modifier
                                    .size(20.dp),
                                imageVector = Icons.Default.KeyboardArrowUp,
                                contentDescription = ""
                            )
                        }
                    }
                }
            }
            if(states.openAndClose){
                ProfileProperty(label = "Local Government Area", value = states.patient?.lgaName ?: "")
                ProfileProperty(label = "Facility", value = states.patient?.facilityName ?: "")
                ProfileProperty(label = "Hospital Number", value = states.patient?.hospitalNumber ?: "")
                ProfileProperty(label = "Unique ID", value = states.patient?.uniqueId ?: "")
                ProfileProperty(label = "Age", value = states.patient?.age.toString() ?: "")
                ProfileProperty(label = "SEX", value = states.patient?.gender ?: "")
            }
        }
    }
}

@Composable
fun ProfileProperty(label: String, value: String?) {
    ListItem(
        headlineContent = {
            Text(
                text = label,
                style = TextStyle(
                    fontWeight = FontWeight.ExtraBold
                )
                //modifier = Modifier.height(24.dp),
                //style = MaterialTheme.typography.bodyMedium,
            )
        },
        supportingContent = {
            Text(
                text = value!!,
                //modifier = Modifier.height(24.dp),
                //style = MaterialTheme.typography.bodySmall,
                //overflow = TextOverflow.Visible
            )
        },
    )
}

@Composable
fun BlinkingLoadingText(text: String) {
    val infiniteTransition = rememberInfiniteTransition(label = "")
    val alpha = infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 500, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ), label = ""
    )

    Text(
        text = text,
        style = TextStyle(
            fontWeight = FontWeight.Bold,
        ),
    )
}


@Preview
@Composable
private fun PreviewPatientBioData(){
    val patientId: String = "uruurorororor"
    E2SITheme {
        PatientBioData(patientId)
    }
}

