package org.ecews.e2si.features.e2si_forms.presentation.diary.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FabPosition
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import org.ecews.e2si.features.e2si_forms.domain.models.Client
import org.ecews.e2si.features.e2si_forms.presentation.diary.events.ClientEvents
import org.ecews.e2si.features.e2si_forms.presentation.diary.viewmodels.ClientViewModel

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun ClientViewScreen () {
    val clientViewModel: ClientViewModel = hiltViewModel();
    val states = clientViewModel.clientState.value
    Scaffold (
        modifier = Modifier.padding(bottom = 80.dp),
        floatingActionButton = {
            Box(
                modifier = Modifier,
                Alignment.BottomEnd
            ){
                ExtendedFloatingActionButton(
                    onClick = {
                        clientViewModel.onEvent(ClientEvents.OpenAddClient)
                    },
                    text ={ Text(text = "New Client") },
                    icon = {
                        Icon(Icons.Filled.Add, "Add Data Collection")
                    }
                )
            }
        },
        floatingActionButtonPosition = FabPosition.End,
    ) {
        Column (

        ) {
            Spacer(modifier = Modifier.size(10.dp))
            Text(text = "Active Clients", fontWeight = FontWeight.ExtraBold, fontSize = 20.sp)
            Spacer(modifier = Modifier.size(10.dp))
            HorizontalDivider()
            Spacer(modifier = Modifier.size(10.dp))

            LazyColumn(modifier = Modifier.fillMaxSize()){
                items(states.clients){client ->
                    ClientListView(client)
                }
            }

        }

        if(clientViewModel.clientState.value.openClient){
            // AddEditClientDialog()
        }

    }
}

@Composable
fun ClientListView (client: Client) {

}