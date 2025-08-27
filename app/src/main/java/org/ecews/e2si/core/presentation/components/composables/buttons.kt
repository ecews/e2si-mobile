package org.ecews.e2si.core.presentation.components.composables

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.ecews.e2si.ui.theme.E2SITheme


@Composable
fun OutlinedButtonExample() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OutlinedButton(
            onClick = { /* Handle button click */ },
            modifier = Modifier.padding(8.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.primary
            ),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary)
        ) {
            Text("Outlined Button")
        }
    }
}

@Composable
fun CustomButton(text: String, isSelected: Boolean, onClick: () -> Unit) {
    val backgroundColor = if (isSelected) MaterialTheme.colorScheme.surfaceTint else MaterialTheme.colorScheme.surfaceContainerLow
    val textColor = if (isSelected) MaterialTheme.colorScheme.surface else MaterialTheme.colorScheme.onSurface

    FilledTonalButton(
        onClick = onClick,
        shape = RoundedCornerShape(8.dp),
        colors = ButtonDefaults.filledTonalButtonColors(containerColor = backgroundColor)
    ) {
        Text(text, color = textColor)
    }
}


@Composable
fun <T> RadioButtonGroup(
    label: String,
    options: List<T>,
    selectedOption: String,
    onOptionSelected: (T) -> Unit,
    optionLabel: @Composable (T) -> Unit
) {
    Column(Modifier.selectableGroup()) {
        Text(text = label, style = TextStyle(
            fontWeight = FontWeight.ExtraBold, fontSize = 15.sp
        )
        )
        Spacer(modifier = Modifier.padding(top = 4.dp, bottom = 4.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(5.dp)
            //verticalAlignment = Alignment.CenterHorizontally
        ) {
            options.forEach { option ->
                RadioButton (
                    modifier = Modifier,/*.selectable(
                        selected = (option == selectedOption.value),
                        onClick = { onOptionSelected(option) },
                        role = Role.RadioButton)*/
                    selected = (option == selectedOption),
                    onClick = { onOptionSelected(option) }
                )
                optionLabel(option)
            }
        }
    }
}

@Composable
@Preview(showBackground = true)
fun RadioButtonGroupPreview() {
    val options = listOf("Option 1", "Option 2", "Option 3")
    var selectedOption = options[0]

    E2SITheme {
        RadioButtonGroup(
            options = options,
            selectedOption = selectedOption,
            onOptionSelected = { selectedOption = it },
            optionLabel = { Text(it) },
            label = "Require next Consultation"
        )
    }
}

@Preview
@Composable
private fun PreviewCustomButton() {
    E2SITheme {
        CustomButton(text = "Test", isSelected = true) {

        }
    }
}

@Preview(showBackground = true)
@Composable
fun OutlinedButtonPreview() {
    E2SITheme {
        OutlinedButtonExample()
    }
}