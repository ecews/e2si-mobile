package org.ecews.e2si.features.e2si_forms.presentation.appointment.screens

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import org.ecews.e2si.core.presentation.components.composables.AppTextField
import org.ecews.e2si.core.presentation.components.composables.DateField
import org.ecews.e2si.features.e2si_forms.presentation.appointment.events.AppointmentDetailEvents
import org.ecews.e2si.features.e2si_forms.presentation.appointment.events.FollowUpEvents
import org.ecews.e2si.features.e2si_forms.presentation.appointment.viewmodels.AppointmentDetailPageViewModel
import org.ecews.e2si.features.e2si_forms.presentation.medical_notes.events.CreateConsultationEvents
import java.time.LocalDate


@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FollowUpBottomSheet(appointmentDetailPageViewModel: AppointmentDetailPageViewModel) {
    val sheetState = rememberModalBottomSheetState()
    ModalBottomSheet(
        modifier = Modifier.height(500.dp),
        onDismissRequest = {
            appointmentDetailPageViewModel.onEvent(AppointmentDetailEvents.ShowFollowUpBottomSheet(false))
        },
        sheetState = sheetState,
    ) {
       Column (
           modifier = Modifier.padding(20.dp)
       ) {
           val wellnessStatus = appointmentDetailPageViewModel.appointmentDetailState
               .value.followUp?.wellnessStatus ?: ""
           val medicationStatus = appointmentDetailPageViewModel.appointmentDetailState
               .value.followUp?.medicationStatus ?: ""
           val followDate = appointmentDetailPageViewModel.appointmentDetailState
               .value.followUp?.followupDate
           AppTextField(
               value = wellnessStatus,
               label = "Wellness Status",
               placeholder = "Wellness status",
               onValueChange = {
                   appointmentDetailPageViewModel.onFollowUpEvent(FollowUpEvents.UpdateWellnessStatus(it))
               },
               keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text, imeAction = ImeAction.Next),
               errorStatus = false
           )
           Spacer(modifier = Modifier.height(10.dp))
           AppTextField(
               value = medicationStatus,
               label = "Medication Status",
               placeholder = "Medication status",
               onValueChange = {
                   appointmentDetailPageViewModel.onFollowUpEvent(FollowUpEvents.UpdateMedicationStatus(it))
               },
               keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text, imeAction = ImeAction.Next),
               errorStatus = false
           )
           Spacer(modifier = Modifier.height(10.dp))
           DateField(
               value = followDate?.toString() ?: "",
               label = "Next Consultation Date (If yes)",
               placeholder = "Choose Date",
               dateValidator = {
                   it.isEqual(LocalDate.now()) || it.isAfter(LocalDate.now())
               },
               onDateChange = {
                   appointmentDetailPageViewModel.onFollowUpEvent(FollowUpEvents.UpdateFollowUpDate(it))
               },
               onClear = {
                   appointmentDetailPageViewModel.onFollowUpEvent(FollowUpEvents.UpdateFollowUpDate(null))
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
                   appointmentDetailPageViewModel.onFollowUpEvent(FollowUpEvents.SaveFollowUp)
               },
               border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary),
               colors = ButtonColors(
                   contentColor = MaterialTheme.colorScheme.surface,
                   containerColor = MaterialTheme.colorScheme.primary,
                   disabledContentColor = MaterialTheme.colorScheme.inverseOnSurface,
                   disabledContainerColor = MaterialTheme.colorScheme.onTertiaryContainer
               )
           ) {
               Text(text = "Save Medical Notes")
           }
           /*Box (
               modifier = Modifier
                   .padding(start = 20.dp, end = 20.dp, top = 130.dp)
                   .size(width = 400.dp, height = 50.dp)
           ){

           }*/

       }
    }
}