package com.example.postoffice.feature.presentation.add_edit_account_screen.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
fun AmountTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String = "Amount", // Added a label for better UX
    // Default KeyboardOptions for numeric input and "Done" action
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default.copy(
        keyboardType = KeyboardType.Number, // Good for amounts
        imeAction = ImeAction.Done
    ),
    // KeyboardActions to handle the "Done" action
    keyboardActions: KeyboardActions? = null // Allow null to use default from TextField if needed
) {
    // Get the LocalFocusManager
    val focusManager = LocalFocusManager.current

    // If keyboardActions are not provided by the caller, define a default one
    val effectiveKeyboardActions = keyboardActions ?: KeyboardActions(
        onDone = {
            // The value should already be updated by TextField's onValueChange as user types.
            // Here, we just clear focus to hide the keyboard.
            focusManager.clearFocus()
        }
    )

    OutlinedTextField( // Using OutlinedTextField as an example
        value = value,
        onValueChange = { newValue ->
            // This is called on every character change.
            // The state holding `value` in the parent composable will be updated here.
            onValueChange(newValue)
        },
        modifier = modifier.fillMaxWidth().padding(8.dp),
        label = { Text(label) },
        keyboardOptions = keyboardOptions,
        keyboardActions = effectiveKeyboardActions, // Use the determined keyboard actions
        singleLine = true
    )
}