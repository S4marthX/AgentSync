package com.example.postoffice.feature.presentation.add_edit_entry_screen

import android.content.Intent
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.outlined.Cancel
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.postoffice.feature.domain.model.Account
import com.example.postoffice.feature.presentation.add_edit_entry_screen.components.AutoCompleteNameSearch
import com.example.postoffice.feature.presentation.add_edit_entry_screen.components.EntryAmountTextField
import com.example.postoffice.feature.presentation.util.Screen
import com.example.postoffice.ui.theme.accent
import com.example.postoffice.ui.theme.primary
import com.example.postoffice.ui.theme.text

@OptIn(ExperimentalMaterial3Api::class)
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AddEditEntryScreen(
    navController: NavController,
    viewModel: AddEditEntryViewModel = hiltViewModel()
){
    val name by viewModel.searchQuery.collectAsState()
    val amount by viewModel.amountInput.collectAsState()
    val suggestions by viewModel.searchResults.collectAsState()
    val isSaveEnabled by viewModel.isSaveEnabled.collectAsState()
    val showError by viewModel.showError.collectAsState()

    val snackBarHostState = remember { SnackbarHostState() }


    LaunchedEffect(key1 = true) {
        viewModel.uiEvent.collect { event ->
            when (event) {
                is UiEvent.SaveSuccess -> {
                    snackBarHostState.showSnackbar(
                        message = "Entry Saved",
                        duration = SnackbarDuration.Short
                    )
                    navController.navigateUp()
                }
                is UiEvent.ShowError -> {
                    snackBarHostState.showSnackbar(
                        message = event.message,
                        duration = SnackbarDuration.Short
                    )
                }
                else -> {
                    null
                }
            }
        }
    }

    Scaffold (
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    if (isSaveEnabled) {
                        viewModel.onSaveClick()
                    } else {
                        null
                    }
                },
                containerColor = primary,
            ) {
                Icon(imageVector = Icons.Default.Save, contentDescription = "save", tint = Color.White)
            }
        },
        snackbarHost = {
            SnackbarHost(hostState = snackBarHostState)
        },
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Add Entry"
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent
                ),
                actions = {
                    IconButton(
                        onClick = {
                            navController.navigateUp()
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Cancel,
                            contentDescription = "cancel",
                            tint = accent
                        )
                    }
                }
            )
        }
    ){ it ->
        Column (
            modifier = Modifier
                .fillMaxSize()
                .padding(it)
        ) {

            Spacer(modifier = Modifier.height(16.dp))

            Column(modifier = Modifier.padding(16.dp)) {
                // Your stateless AutoComplete composable
                AutoCompleteNameSearch(
                    query = name,
                    onQueryChange = {
                        viewModel.onNameChange(it)
                        viewModel.onAccountSelected(null)
                    },
                    suggestions = suggestions,
                    onSuggestionClick = {
                        viewModel.onNameChange(it.name)
                        viewModel.onAccountSelected(it)
                    },
                    isError = showError, // Add error logic if needed
                    errorMessage = "Invalid account!"
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Amount TextField
                EntryAmountTextField(
                    value = amount,
                    onValueChange = {
                        viewModel.onAmountChange(it)
                    }
                )
            }
        }
    }
}
