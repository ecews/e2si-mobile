package org.ecews.e2si.core.presentation.components.composables

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.vanpra.composematerialdialogs.MaterialDialog
import com.vanpra.composematerialdialogs.datetime.date.DatePickerDefaults
import com.vanpra.composematerialdialogs.datetime.date.datepicker
import com.vanpra.composematerialdialogs.rememberMaterialDialogState
import com.vanpra.composematerialdialogs.title
import java.time.LocalDate


@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DateField(
    value: String,
    label: String,
    placeholder: String,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    errorStatus: Boolean = false,
    dateValidator: (LocalDate) -> Boolean,
    onDateChange: (LocalDate) -> Unit,
    onClear: () -> Unit

) {
    // val addEditVaccineStockViewModel: AddEditVaccineStockViewModel = hiltViewModel()
    val dateDialogState = rememberMaterialDialogState()

    Column (
        modifier = Modifier//.background(Color.White)
    ) {
        Text(text = label, style = TextStyle(
            fontWeight = FontWeight.ExtraBold, fontSize = 15.sp,
        ), modifier = Modifier.padding(bottom = 0.dp))
        Spacer(modifier = Modifier.padding(top = 4.dp))
        Box {
            OutlinedTextField(
                readOnly = true,
                value= value,
                onValueChange = {
                },
                // label = { Text(text = label) },
                placeholder = { Text(text = placeholder) },
                modifier = Modifier.fillMaxWidth().background(
                    color = Color.Transparent
                ),
                keyboardOptions = KeyboardOptions.Default,
                trailingIcon = {
                    IconButton(
                        onClick = {
                            dateDialogState.show()
                        }
                    ) {
                        Icon(imageVector = Icons.Default.CalendarMonth, contentDescription = null)
                    }
                },
                visualTransformation = visualTransformation,
                isError = errorStatus,
                singleLine = true,

                )
        }

        MaterialDialog (
            dialogState = dateDialogState,
            onCloseRequest = {
                // addEditVaccineStockViewModel.onEvent(AddEditVaccinationStockEvents.DateChanged(it.toString()))
            },
            buttons = {
                positiveButton(text = "Ok", textStyle = TextStyle(color = MaterialTheme.colorScheme.primary)){

                }
                negativeButton(text = "Cancel", textStyle = TextStyle(color = MaterialTheme.colorScheme.error))
                button(
                    text = "Clear",
                    textStyle = TextStyle(color = MaterialTheme.colorScheme.inversePrimary),
                    onClick = onClear
                )
            },
        ) {
            datepicker(
                initialDate = LocalDate.now(),
                title = label,
                onDateChange = onDateChange,
                waitForPositiveButton = false,
                allowedDateValidator = dateValidator,
                colors = DatePickerDefaults.colors(
                    headerBackgroundColor = MaterialTheme.colorScheme.primary,
                    dateActiveBackgroundColor = MaterialTheme.colorScheme.primary,
                    dateActiveTextColor = Color.White,
                )
            )
        }
    }


}