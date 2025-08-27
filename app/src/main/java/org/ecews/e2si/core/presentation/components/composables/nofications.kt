package org.ecews.e2si.core.presentation.components.composables

import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect

@Composable
fun ErrorSnackbar(
    snackbarHostState: SnackbarHostState,
    errorMessage: String,
    onDismiss: () -> Unit
) {
    LaunchedEffect(snackbarHostState) {
        val result = snackbarHostState.showSnackbar(
            message = errorMessage,
            actionLabel = "Dismiss"
        )
        if (result == SnackbarResult.ActionPerformed) {
            onDismiss()
        }
    }
}