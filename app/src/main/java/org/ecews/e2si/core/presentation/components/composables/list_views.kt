package org.ecews.e2si.core.presentation.components.composables

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.ecews.e2si.features.e2si_forms.data.remote.dto.AppointmentResponse
import org.ecews.e2si.features.e2si_forms.data.remote.dto.ConsultationResponse
import org.ecews.e2si.features.e2si_forms.data.remote.dto.PatientResponse
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun ListItemView(
    appointmentResponse: AppointmentResponse,
    onItemClick:() -> Unit,
    onAppointmentDateChanged: (() -> Unit?)?,
){
    val dateInWord = formatDateToWords(appointmentResponse.clientsAgreedDateOfVisit)

    ListItem(
        modifier = Modifier.fillMaxWidth()
            .clickable(onClick = onItemClick),
        headlineContent = { Text(text = appointmentResponse.uniqueId, style = TextStyle(fontWeight = FontWeight.ExtraBold)) },
        overlineContent = {
            if (appointmentResponse.consultationDateChangeRequested && onAppointmentDateChanged != null){
                Text("An expert changed appointment date")
            }
        },
        supportingContent = { Text(text= capitalizeFirstLetter(appointmentResponse.areaOfSpecialty)) },
        leadingContent = {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(35.dp)
                    .background(
                        color = MaterialTheme.colorScheme.primary,
                        shape = CircleShape
                    )
            ) {
                Text(
                    text = appointmentResponse.sex[0].uppercase(),
                    color = MaterialTheme.colorScheme.surface,
                    style = TextStyle(
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    )
                )
            }
        },
        trailingContent = {
            Row (
                horizontalArrangement = Arrangement.spacedBy(space = 15.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {

                if (appointmentResponse.consultationDateChangeRequested && onAppointmentDateChanged != null){
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(40.dp)
                            .background(
                                color = MaterialTheme.colorScheme.surface,
                            )
                            .border(
                                width = 0.8.dp,
                                color = MaterialTheme.colorScheme.primary,
                                shape = RoundedCornerShape(8.dp)
                            ).clickable {
                                if (onAppointmentDateChanged != null) {
                                    onAppointmentDateChanged()
                                }
                            }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Visibility,
                            contentDescription = "View",
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }

                Column (
                    modifier = Modifier
                        .size(50.dp), // Set the size for the trailing content
                    verticalArrangement = Arrangement.Top,
                    horizontalAlignment = Alignment.Start
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(30.dp)
                            .background(
                                color = MaterialTheme.colorScheme.surface,
                            )
                            .border(
                                width = 0.8.dp,
                                color = MaterialTheme.colorScheme.primary,
                                shape = RoundedCornerShape(8.dp)
                            )
                    ) {
                        Text(
                            text = dateInWord.day.toString(),
                            color = MaterialTheme.colorScheme.primary,
                            style = TextStyle(
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp
                            )
                        )
                    }
                    Spacer(modifier = Modifier.padding(top = 5.dp))
                    Text(
                        text = dateInWord.month!!,
                        style = TextStyle(
                            fontWeight = FontWeight.Bold,
                            fontSize = 10.sp
                        )
                    )
                }
            }
        },
        shadowElevation = 10.dp,
    )
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun ConsultationCompletedLV(
    consultation: ConsultationResponse,
    onItemClick:() -> Unit
){
    val dateInWord = formatDateToWords(consultation.consultationCompletion.actualConsultationDate)
    ListItem(
        modifier = Modifier.fillMaxWidth()
            .clickable(onClick = onItemClick),
        headlineContent = { Text(text = consultation.patientDetailDto.uniqueId, style = TextStyle(fontWeight = FontWeight.ExtraBold)) },
        // overlineContent = { Text("OVERLINE") },
        supportingContent = { Text(text= capitalizeFirstLetter(consultation.patientDetailDto.hospitalNumber)) },
        leadingContent = {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(35.dp)
                    .background(
                        color = MaterialTheme.colorScheme.primary,
                        shape = CircleShape
                    )
            ) {
                Text(
                    text = consultation.patientDetailDto.sex[0].uppercase(),
                    color = MaterialTheme.colorScheme.surface,
                    style = TextStyle(
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    )
                )
            }
        },
        trailingContent = {
            Column {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(30.dp)
                        .background(
                            color = MaterialTheme.colorScheme.surface,
                        )
                        .border(
                            width = 0.8.dp,
                            color = MaterialTheme.colorScheme.primary,
                            shape = RoundedCornerShape(8.dp)
                        )
                ) {
                    Text(
                        text = dateInWord.day.toString(),
                        color = MaterialTheme.colorScheme.primary,
                        style = TextStyle(
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp
                        )
                    )
                }
                Spacer(modifier = Modifier.padding(top = 3.dp))
                Text(
                    text = dateInWord.month!!,
                    style = TextStyle(
                        fontWeight = FontWeight.Bold,
                        fontSize = 10.sp
                    )
                )
            }
        },
        shadowElevation = 5.dp,
    )
}

@Composable
fun SearchResultListItemView(
    patientResponse: PatientResponse,
    onItemClick:() -> Unit
){
    val initials = if (!patientResponse.surname.isNullOrEmpty() && !patientResponse.firstName.isNullOrEmpty()) {
        patientResponse.surname[0].uppercaseChar() + patientResponse.firstName[0].uppercaseChar().toString()
    } else {
        ""
    }
    ListItem(
        modifier = Modifier.fillMaxWidth()
            .clickable(onClick = onItemClick),
        headlineContent = { Text(text = "${patientResponse.surname} ${patientResponse.firstName}",
            style = TextStyle(fontWeight = FontWeight.ExtraBold)) },
        // overlineContent = { Text("OVERLINE") },
        supportingContent = { Text(text= "Hospital Number: " + patientResponse.hospitalNumber) },
        leadingContent = {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(35.dp)
                    .background(
                        color = MaterialTheme.colorScheme.primary,
                        shape = CircleShape
                    )
            ) {
                Text(
                    text = initials,
                    color = MaterialTheme.colorScheme.surface,
                    style = TextStyle(
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    )
                )
            }
        },
        shadowElevation = 0.5.dp,
    )
}

fun capitalizeFirstLetter(input: String): String {
    if (input.isEmpty()) return input
    return input[0].uppercaseChar() + input.substring(1)
}

data class DateInWords(val day: Int?, val month: String?)

@RequiresApi(Build.VERSION_CODES.O)
fun formatDateToWords(date: LocalDate?): DateInWords {
    val day = date?.dayOfMonth
    val monthFormatter = DateTimeFormatter.ofPattern("MMMM", Locale.ENGLISH)
    val monthInWords = date?.format(monthFormatter)

    return DateInWords(day!!, monthInWords!!)
}

/*
@RequiresApi(Build.VERSION_CODES.O)
@Preview
@Composable
private fun PreviewListItemView() {
    val appointmentResponse: AppointmentResponse? = null
    E2SITheme {
        if (appointmentResponse != null) {
            ListItemView(appointmentResponse, {})
        }
    }
}*/
