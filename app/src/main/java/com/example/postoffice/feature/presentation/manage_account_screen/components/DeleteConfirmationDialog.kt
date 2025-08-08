package com.example.postoffice.feature.presentation.manage_account_screen.components

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Warning

/**
 * A confirmation dialog to warn the user before deleting an item.
 *
 * @param onDismissRequest Called when the user dismisses the dialog (e.g., by clicking outside or pressing back).
 * @param onConfirm Called when the user clicks the "Delete" button.
 * @param accountName The name of the account to be deleted, shown in the dialog text.
 */
@Composable
fun DeleteConfirmationDialog(
    onDismissRequest: () -> Unit,
    onConfirm: () -> Unit,
    accountName: String
) {
    AlertDialog(
        icon = {
            Icon(Icons.Default.Warning, contentDescription = "Warning Icon")
        },
        title = {
            Text(text = "Delete Account?")
        },
        text = {
            Text(text = "Are you sure you want to delete the account \"$accountName\"? This action cannot be undone.")
        },
        onDismissRequest = onDismissRequest,
        confirmButton = {
            TextButton(
                onClick = onConfirm
            ) {
                Text("Delete")
            }
        },
        dismissButton = {
            TextButton(
                onClick = onDismissRequest
            ) {
                Text("Cancel")
            }
        }
    )
}