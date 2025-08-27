package org.ecews.e2si.features.e2si_forms.presentation.appointment.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.ecews.e2si.core.presentation.components.composables.AppDropDown
import org.ecews.e2si.core.presentation.components.composables.DateField
import org.ecews.e2si.core.utils.visitModes
import org.ecews.e2si.features.e2si_forms.presentation.appointment.events.AppointmentDetailEvents
import org.ecews.e2si.features.e2si_forms.presentation.appointment.events.ChangeAppointmentDateEvents
import org.ecews.e2si.features.e2si_forms.presentation.appointment.viewmodels.AppointmentDetailPageViewModel
import java.time.LocalDate

@OptIn(ExperimentalMaterial3Api::class)
@Composable
@SuppressLint("NewApi")
fun ChangeAppointmentDate (appointmentDetailPageViewModel: AppointmentDetailPageViewModel) {
    val sheetState = rememberModalBottomSheetState()
    val isAccepted = appointmentDetailPageViewModel.appointmentDetailState.value.isAccepted
    val loading = appointmentDetailPageViewModel.appointmentDetailState.value.loading
    val acceptanceDate = appointmentDetailPageViewModel.appointmentDetailState
        .value.changeAppointmentDate?.acceptableDate
    ModalBottomSheet(
        modifier = Modifier.height(500.dp),
        onDismissRequest = {
            appointmentDetailPageViewModel.onEvent(AppointmentDetailEvents.ShowChangeAppointmentDate(false))
            appointmentDetailPageViewModel.onEvent(AppointmentDetailEvents.IsAccepted(false))
            appointmentDetailPageViewModel.onChangeAppointmentDate(ChangeAppointmentDateEvents.UpdateModeOfVisit(modeOfVisit = ""))
        },
        sheetState = sheetState,
    ) {
        Column (
            modifier = Modifier.padding(20.dp)
        ) {
            if (!isAccepted){
                DateField(
                    value =  acceptanceDate?.toString() ?: "",
                    label = "New Date of Appointment",
                    placeholder = "Choose Date",
                    dateValidator = { (it.isAfter(LocalDate.now()) || it.isEqual(LocalDate.now())) },
                    onDateChange = {
                        appointmentDetailPageViewModel.onChangeAppointmentDate(ChangeAppointmentDateEvents.UpdateAcceptanceDate(it))
                    },
                    onClear = {
                        appointmentDetailPageViewModel.onChangeAppointmentDate(ChangeAppointmentDateEvents.UpdateAcceptanceDate(null))
                    }
                )
                Spacer(modifier = Modifier.height(20.dp))
            }

            AppDropDown(
                selectedKey = appointmentDetailPageViewModel.appointmentDetailState.value.changeAppointmentDate!!.modeOfVisit,
                label = "Visit Mode",
                placeholder = "Select visit mode",
                items = visitModes, //items,
                onValueChange = {
                    appointmentDetailPageViewModel.onChangeAppointmentDate(ChangeAppointmentDateEvents.UpdateModeOfVisit(it))
                }
            )
            Spacer(modifier = Modifier.height(20.dp))
            OutlinedButton(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp)
                    //.fillMaxSize()
                    .background(MaterialTheme.colorScheme.surface),
                shape = RoundedCornerShape(8.dp),
                onClick = {
                    appointmentDetailPageViewModel.onChangeAppointmentDate(ChangeAppointmentDateEvents.SubmitRequest)
                },
                border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary),
                colors = ButtonColors(
                    contentColor = MaterialTheme.colorScheme.surface,
                    containerColor = MaterialTheme.colorScheme.primary,
                    disabledContentColor = MaterialTheme.colorScheme.inverseOnSurface,
                    disabledContainerColor = MaterialTheme.colorScheme.onTertiaryContainer
                )
            ) {
                if(loading){
                    CircularProgressIndicator(
                        color = MaterialTheme.colorScheme.onPrimary,
                        trackColor = MaterialTheme.colorScheme.onSurface,
                        strokeWidth = 3.dp,
                        modifier = Modifier.size(24.dp) // Adjust size as needed
                    )
                }else {
                    Text(text = "Submit Request")
                }
            }
        }
    }
}