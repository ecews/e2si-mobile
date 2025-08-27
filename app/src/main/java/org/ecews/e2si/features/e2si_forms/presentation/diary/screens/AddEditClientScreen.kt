package org.ecews.e2si.features.e2si_forms.presentation.diary.screens

import android.annotation.SuppressLint
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.hilt.navigation.compose.hiltViewModel
import org.ecews.e2si.core.presentation.components.composables.AppDropDown
import org.ecews.e2si.core.presentation.components.composables.AppTextField
import org.ecews.e2si.core.presentation.components.composables.DateField
import org.ecews.e2si.core.utils.facilities
import org.ecews.e2si.core.utils.lgas
import org.ecews.e2si.core.utils.statesN
import org.ecews.e2si.features.e2si_forms.presentation.diary.events.ClientEvents
import org.ecews.e2si.features.e2si_forms.presentation.diary.viewmodels.ClientViewModel
import java.time.LocalDate


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditClient (){
    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()
    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            Box(
                modifier = Modifier.padding(10.dp), Alignment.Center
            ){
                // VaccinationSearch()
                Text(text = "Add Client to Diary")
            }
        }
    ) {
        Column(
            modifier = Modifier.padding(it)
        ) {
            
        }
    }
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditClientDialog () {
    val clientViewModel: ClientViewModel = hiltViewModel();
    val states = clientViewModel.clientState.value
    Dialog(onDismissRequest = {clientViewModel.onEvent(ClientEvents.CloseAddClient)}) {
        Scaffold (
            topBar = {
                TopAppBar(
                    title = {
                        Text(text = "Add Client")
                    },
                    navigationIcon = {
                        IconButton(onClick = {clientViewModel.onEvent(ClientEvents.CloseAddClient)}) {
                            Icon(Icons.Filled.Close, "backIcon")
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        titleContentColor = MaterialTheme.colorScheme.onPrimary,
                        navigationIconContentColor = MaterialTheme.colorScheme.onPrimary,
                        actionIconContentColor = MaterialTheme.colorScheme.onSecondary
                    )
                )
            },
        ){
            Column (
                modifier = Modifier
                    .padding(top = 70.dp, start = 20.dp, end = 20.dp)
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background)
                    .verticalScroll(rememberScrollState()) ,
            ) {
                AppDropDown(
                    selectedKey = "",
                    label = "State",
                    placeholder = "State",
                    items = statesN) {

                }
                Spacer(modifier = Modifier.size(20.dp))
                AppDropDown(
                    selectedKey = "",
                    label = "LGA",
                    placeholder = "LGA",
                    items = lgas) {

                }
                Spacer(modifier = Modifier.size(20.dp))
                AppDropDown(
                    selectedKey = "",
                    label = "Facility",
                    placeholder = "Facility",
                    items = facilities) {

                }
                Spacer(modifier = Modifier.size(15.dp))
                AppTextField(
                    value = "",
                    label = "Unique ID",
                    placeholder = "Unique ID",
                    onValueChange = {
                        // addEditVaccineStockViewModel.onEvent(AddEditVaccinationStockEvents.BatchNumberChanged(it))
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text, imeAction = ImeAction.Go),
                    // errorStatus = accountState.passwordError != null,
                )
                Spacer(modifier = Modifier.size(15.dp))
                AppTextField(
                    value = "",
                    label = "Client Initials",
                    placeholder = "Client Initials",
                    onValueChange = {
                        // addEditVaccineStockViewModel.onEvent(AddEditVaccinationStockEvents.BatchNumberChanged(it))
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text, imeAction = ImeAction.Go),
                    // errorStatus = accountState.passwordError != null,
                )
                Spacer(modifier = Modifier.size(15.dp))
                AppTextField(
                    value = "",
                    label = "Age",
                    placeholder = "Age",
                    onValueChange = {
                        // addEditVaccineStockViewModel.onEvent(AddEditVaccinationStockEvents.BatchNumberChanged(it))
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number, imeAction = ImeAction.Go),
                    // errorStatus = accountState.passwordError != null,
                )
                Spacer(modifier = Modifier.size(15.dp))
                AppTextField(
                    value = "",
                    label = "Presenting Complaint",
                    placeholder = "Presenting Complaint",
                    onValueChange = {
                        // addEditVaccineStockViewModel.onEvent(AddEditVaccinationStockEvents.BatchNumberChanged(it))
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text, imeAction = ImeAction.Go),
                    // errorStatus = accountState.passwordError != null,
                )
                Spacer(modifier = Modifier.size(15.dp))
                AppTextField(
                    value = "",
                    label = "History of Presenting Complaint",
                    placeholder = "History of Presenting Complaint",
                    onValueChange = {
                        // addEditVaccineStockViewModel.onEvent(AddEditVaccinationStockEvents.BatchNumberChanged(it))
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text, imeAction = ImeAction.Go),
                    // errorStatus = accountState.passwordError != null,
                )
                Spacer(modifier = Modifier.size(15.dp))
                AppTextField(
                    value = "",
                    label = "Relevant Physical Examination Findings",
                    placeholder = "Relevant Physical Examination Findings",
                    onValueChange = {
                        // addEditVaccineStockViewModel.onEvent(AddEditVaccinationStockEvents.BatchNumberChanged(it))
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text, imeAction = ImeAction.Go),
                    // errorStatus = accountState.passwordError != null,
                )
                Spacer(modifier = Modifier.size(15.dp))
                AppTextField(
                    value = "",
                    label = "Relevant Investigation Findings",
                    placeholder = "Relevant Investigation Findings",
                    onValueChange = {
                        // addEditVaccineStockViewModel.onEvent(AddEditVaccinationStockEvents.BatchNumberChanged(it))
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text, imeAction = ImeAction.Go),
                    // errorStatus = accountState.passwordError != null,
                )
                Spacer(modifier = Modifier.size(15.dp))
                AppTextField(
                    value = "",
                    label = "Relevant Past Medical History (BP, TB, DM, VL, ART Regimen and other comorbidities)",
                    placeholder = "Relevant Past Medical History (BP, TB, DM, VL, ART Regimen and other comorbidities)",
                    onValueChange = {
                        // addEditVaccineStockViewModel.onEvent(AddEditVaccinationStockEvents.BatchNumberChanged(it))
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text, imeAction = ImeAction.Go),
                    // errorStatus = accountState.passwordError != null,
                )
                Spacer(modifier = Modifier.size(15.dp))
                AppTextField(
                    value = "",
                    label = "Working Diagnosis",
                    placeholder = "Working Diagnosis",
                    onValueChange = {
                        // addEditVaccineStockViewModel.onEvent(AddEditVaccinationStockEvents.BatchNumberChanged(it))
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text, imeAction = ImeAction.Go),
                    // errorStatus = accountState.passwordError != null,
                )
                Spacer(modifier = Modifier.size(15.dp))
                AppTextField(
                    value = "",
                    label = "Area of specialty",
                    placeholder = "Area of specialty",
                    onValueChange = {
                        // addEditVaccineStockViewModel.onEvent(AddEditVaccinationStockEvents.BatchNumberChanged(it))
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text, imeAction = ImeAction.Go),
                    // errorStatus = accountState.passwordError != null,
                )
                Spacer(modifier = Modifier.size(15.dp))
                AppTextField(
                    value = "",
                    label = "Area of specialty",
                    placeholder = "Area of specialty",
                    onValueChange = {
                        // addEditVaccineStockViewModel.onEvent(AddEditVaccinationStockEvents.BatchNumberChanged(it))
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text, imeAction = ImeAction.Go),
                    // errorStatus = accountState.passwordError != null,
                )
                Spacer(modifier = Modifier.size(15.dp))
                DateField(
                    value = null.toString(), //state.vaccineStockDate,
                    label = "Clients Agreed Date of Visit by E2SI",
                    placeholder = "Clients Agreed Date of Visit by E2SI",
                    dateValidator = {
                        (it.isAfter(LocalDate.of(2023, 1,1)) || it.isEqual(LocalDate.of(2023, 1,1))) &&
                                (it.isBefore(LocalDate.now()) || it.isEqual(LocalDate.now()))
                    },
                    onDateChange = {
                        // addEditVaccineStockViewModel.onEvent(AddEditVaccinationStockEvents.DateChanged(it.toString()))
                    },
                    onClear = {
                        // addEditVaccineStockViewModel.onEvent(AddEditVaccinationStockEvents.DateChanged(""))
                    }
                )
                Spacer(modifier = Modifier.size(20.dp))
                AppTextField(
                    value = "",
                    label = "Requested By ",
                    placeholder = "Requested By ",
                    onValueChange = {
                        // addEditVaccineStockViewModel.onEvent(AddEditVaccinationStockEvents.BatchNumberChanged(it))
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text, imeAction = ImeAction.Go),
                    // errorStatus = accountState.passwordError != null,
                )/**/
            }
        }

    }
}