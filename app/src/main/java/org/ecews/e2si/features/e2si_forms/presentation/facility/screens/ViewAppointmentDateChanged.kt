package org.ecews.e2si.features.e2si_forms.presentation.facility.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.Surface
import org.ecews.e2si.features.e2si_forms.data.remote.dto.ExpertAcceptanceDTO
import android.annotation.SuppressLint
import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import org.ecews.e2si.core.presentation.components.composables.AppDropDown
import org.ecews.e2si.core.utils.status
import org.ecews.e2si.features.e2si_forms.presentation.facility.events.FacilityHomePageEvents
import org.ecews.e2si.features.e2si_forms.presentation.facility.viewmodels.FacilityHomePageViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
@SuppressLint("NewApi")
fun ViewAppointDateChange (
    facilityHomePageViewModel: FacilityHomePageViewModel
) {
    val sheetState = rememberModalBottomSheetState()
    val expertAcceptances = facilityHomePageViewModel.facilityHomePageState.value.listOfExpertAcceptances

    val context = LocalContext.current
    LaunchedEffect (context) {
        launch {
            facilityHomePageViewModel.facilityHomeViewUIEvents.collect {event ->
                run {
                    when (event) {
                        is FacilityHomePageViewModel.FacilityHomeViewUIEvent.AppointmentAccepted -> {
                            Toast.makeText(
                                context,
                                "Appointment accepted",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    }
                }
            }
        }
    }

    ModalBottomSheet(
        modifier = Modifier.height(500.dp),
        onDismissRequest = {
            facilityHomePageViewModel.onEvent(FacilityHomePageEvents.ShowExpertAppointmentDateChange(false))
        },
        sheetState = sheetState,
    ) {
        // Track the loading state for each appointment using a map
        val loadingStates = remember { mutableStateMapOf<Int, Boolean>() }
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            items(expertAcceptances) { expert ->
                ExpertAcceptanceItem(
                    expert = expert,
                    isLoading = loadingStates[expert.appointmentId] == true,
                    onAcceptAppointment = {
                        facilityHomePageViewModel.onEvent(FacilityHomePageEvents.AcceptAppointment(id = expert.id))
                    },
                    facilityHomePageViewModel = facilityHomePageViewModel
                )
            }
        }
    }
}

@SuppressLint("NewApi")
@Composable
fun ExpertAcceptanceItem(
    expert: ExpertAcceptanceDTO,
    isLoading: Boolean,
    onAcceptAppointment: () -> Unit,
    facilityHomePageViewModel : FacilityHomePageViewModel
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .background(MaterialTheme.colorScheme.surface),
        shadowElevation = 4.dp,
        shape = RoundedCornerShape(8.dp)
    ) {
        Box(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth()
                .background(
                    color = MaterialTheme.colorScheme.surface,
                    shape = RoundedCornerShape(8.dp)
                )
                .border(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.primary,
                    shape = RoundedCornerShape(8.dp)
                )
                .padding(16.dp) // Inner padding
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp), // Space between Text items
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Doctor ID: ${expert.doctorId}",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "Acceptable Date: ${expert.acceptableDate}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f)
                )
                Text(
                    text = "Mode of Visit: ${expert.modeOfVisit}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                AppDropDown(
                    selectedKey = facilityHomePageViewModel.facilityHomePageState.value.status,
                    label = "Status",
                    placeholder = "Select status",
                    items = status, //items,
                    onValueChange = {
                        facilityHomePageViewModel.onEvent(FacilityHomePageEvents.UpdateStatus(status = it))
                    }
                )

                // Accept Button
                Box(
                    modifier = Modifier
                        .width(95.dp)
                        .height(40.dp)
                ){
                    OutlinedButton(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(MaterialTheme.colorScheme.surface),
                        shape = RoundedCornerShape(8.dp),
                        onClick = onAcceptAppointment,
                        border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary),
                        colors = ButtonColors(
                            contentColor = MaterialTheme.colorScheme.surface,
                            containerColor = MaterialTheme.colorScheme.primary,
                            disabledContentColor = MaterialTheme.colorScheme.inverseOnSurface,
                            disabledContainerColor = MaterialTheme.colorScheme.onTertiaryContainer
                        ),
                        enabled = !isLoading
                    ) {
                        if (isLoading) {
                            CircularProgressIndicator(
                                color = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.size(18.dp) // Adjust size as needed
                            )
                        } else {
                            Text(text = "Accept")
                        }
                    }
                }

            }
        }
    }
}