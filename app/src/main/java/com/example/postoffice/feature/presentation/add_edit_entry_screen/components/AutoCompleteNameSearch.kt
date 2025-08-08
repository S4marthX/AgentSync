package com.example.postoffice.feature.presentation.add_edit_entry_screen.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.postoffice.feature.domain.model.Account

@Composable
fun AutoCompleteNameSearch(
    query: String,
    onQueryChange: (String) -> Unit,
    suggestions: List<Account>,
    onSuggestionClick: (Account) -> Unit,
    isError: Boolean,
    errorMessage: String,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        // Search Text Field
        OutlinedTextField(
            value = query,
            onValueChange = onQueryChange,
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Search Name") },
            singleLine = true,
            isError = isError,
            supportingText = {
                if (isError) {
                    Text(
                        text = errorMessage,
                        color = Color.Red
                    )
                }
            }
        )

        // Only show the list if the query is not blank and there are suggestions
        if (query.isNotBlank() && suggestions.isNotEmpty()) {
            Spacer(modifier = Modifier.height(8.dp))
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 240.dp) // Set a max height for the list
            ) {
                items(suggestions) { suggestion ->
                    Row (
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                onSuggestionClick(suggestion)
                            }
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically

                    ){
                        Text(
                            text = suggestion.name
                        )
                        Text(
                            text = "${suggestion.instAmount}"
                        )
                    }
                    HorizontalDivider()
                }
            }
        }
    }
}