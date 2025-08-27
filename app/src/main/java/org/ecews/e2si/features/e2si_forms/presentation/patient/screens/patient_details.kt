package org.ecews.e2si.features.e2si_forms.presentation.patient.screens

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.ecews.e2si.core.presentation.components.composables.AppCircularIcon
import org.ecews.e2si.core.presentation.components.composables.CustomButton
import org.ecews.e2si.core.presentation.components.composables.E2SIAppBar
import org.ecews.e2si.ui.theme.E2SITheme
import org.ecews.e2si.ui.theme.md_theme_light_dashboard1


@OptIn(ExperimentalFoundationApi::class)
@Composable
fun PatientDetails() {
    Scaffold (
        modifier = Modifier
            .fillMaxSize()
            .background(color = MaterialTheme.colorScheme.surface)
    ) {paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(color = MaterialTheme.colorScheme.surface),
            contentPadding = paddingValues
        ) {
            stickyHeader {
                Column (modifier = Modifier.padding(20.dp)) {
                    E2SIAppBar(
                        navigationIcon = {
                            AppCircularIcon(onClick = {

                            }, icon = Icons.AutoMirrored.Filled.ArrowBack)
                        },
                        actions = {} ,
                        appBarText = "Patient Details",
                    )
                    PagePatientProfile()
                }

            }
        }
    }
}

@Composable
fun PagePatientProfile(){

    Box(modifier = Modifier
        .fillMaxSize()
        .padding(top = 20.dp)){
        Column (
            modifier = Modifier.align(Alignment.Center),
            // verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Surface(
                modifier = Modifier
            ) {
                Box(
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .size(70.dp)
                        .background(
                            color = md_theme_light_dashboard1,
                            shape = RoundedCornerShape(6.dp)
                        ),
                    contentAlignment = Alignment.Center
                ){
                    Text(
                        text = "LA",
                        style = TextStyle(
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 30.sp
                        ),
                    )
                }
            }
            Box(
                modifier = Modifier
                    .padding(top = 15.dp)
                    .align(Alignment.CenterHorizontally)
            ){
                Text(
                    text = "Lexlie Alexander",
                    style = TextStyle(
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp
                    )
                )
            }
            Box(
                modifier = Modifier
                    .padding(top = 5.dp)
                    .align(Alignment.CenterHorizontally)
            ){
                Text(
                    text = "Hypertension, Type 2 Diabetes",
                    style = TextStyle(
                        fontWeight = FontWeight.Medium,
                        fontSize = 10.sp
                    )
                )
            }
            SectionButton()
        }
    }

}

@Composable
fun SectionButton(){
    val buttons = listOf("Pt Card", "Consultant", "History")
    Row (
        modifier = Modifier
            .padding(top = 10.dp, start = 0.dp)
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        buttons.forEach { button ->
            CustomButton(text = button, isSelected = false) {

            }
        }
    }
}

@Preview
@Composable
private fun PreviewPatientDetails() {
    E2SITheme {
        PatientDetails()
    }
}