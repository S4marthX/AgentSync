package com.example.postoffice.feature.presentation.add_edit_account_screen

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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.postoffice.feature.presentation.add_edit_account_screen.components.AmountTextField
import com.example.postoffice.feature.presentation.add_edit_account_screen.components.NameTextField
import com.example.postoffice.feature.presentation.add_edit_entry_screen.AddEditEntryViewModel
import com.example.postoffice.feature.presentation.add_edit_entry_screen.UiEvent
import com.example.postoffice.feature.presentation.add_edit_entry_screen.components.AutoCompleteNameSearch
import com.example.postoffice.feature.presentation.add_edit_entry_screen.components.EntryAmountTextField
import com.example.postoffice.ui.theme.accent
import com.example.postoffice.ui.theme.primary
import com.example.postoffice.ui.theme.text

@OptIn(ExperimentalMaterial3Api::class)
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AddEditAccountScreen(
    navController: NavController,
    viewModel: AddEditAccountViewModel = hiltViewModel()
){
    val name by viewModel.nameInput.collectAsState()
    val amount by viewModel.amountInput.collectAsState()
    val isSaveEnabled by viewModel.isSaveEnabled.collectAsState()

    val snackBarHostState = remember { SnackbarHostState() }


    LaunchedEffect(key1 = true) {
        viewModel.uiEvent.collect { event ->
            when (event) {
                is UiEvent.SaveSuccess -> {
                    snackBarHostState.showSnackbar(
                        message = "Account Saved",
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
                    viewModel.onSaveClick()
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
                        text = "Add Account"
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
        ){
            NameTextField(
                value = name,
                onValueChange = {
                    viewModel.onNameChange(it)
                }
            )
            Spacer(modifier = Modifier.height(16.dp))

            // Amount TextField
            AmountTextField(
                value = amount,
                onValueChange = {
                    viewModel.onAmountChange(it)
                }
            )
        }
    }
}