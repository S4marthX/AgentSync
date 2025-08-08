package com.example.postoffice.feature.presentation.manage_account_screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.postoffice.feature.domain.model.Account
import com.example.postoffice.feature.presentation.manage_account_screen.components.AccountItem
import com.example.postoffice.feature.presentation.manage_account_screen.components.DeleteConfirmationDialog
import com.example.postoffice.feature.presentation.util.Screen
import com.example.postoffice.ui.theme.primary
import com.example.postoffice.ui.theme.text

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AccountScreen(
    viewModel: AccountListViewModel = hiltViewModel(),
    navController : NavController,
    onAccountClick : (Int) -> Unit
) {
    // Collect state from the ViewModel. The UI will recompose whenever these values change.
    val searchQuery by viewModel.searchQuery.collectAsState()
    val accounts by viewModel.displayedAccounts.collectAsState()

    val snackBarHostState = remember { SnackbarHostState() }

    var accountToDelete by remember { mutableStateOf<Account?>(null) }

    // ✨ 2. Show the dialog when accountToDelete is not null
    accountToDelete?.let { account ->
        DeleteConfirmationDialog(
            onDismissRequest = { accountToDelete = null }, // Hide dialog on dismiss
            onConfirm = {
                viewModel.deleteAccount(account) // Perform deletion
                accountToDelete = null // Hide dialog after deletion
            },
            accountName = account.name
        )
    }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = {
                //navigate to add new entry screen
                navController.navigate(Screen.AddEditAccountScreen.route)
            },
                containerColor = primary
            ) {
                Icon(imageVector = Icons.Default.Add, contentDescription = "Add Account", tint = Color.White)
            }
        },
        snackbarHost = {
            SnackbarHost(hostState = snackBarHostState)
        },
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Accounts",
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Search Bar
            OutlinedTextField(
                value = searchQuery,
                onValueChange = {viewModel.onSearchQueryChange(it)},
                modifier = Modifier.fillMaxWidth().padding(8.dp),
                placeholder = { Text("Search by name...") },
                singleLine = true,
                shape = RoundedCornerShape(16.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Accounts List
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(accounts, key = { it.id }) { account ->
                    AccountItem(
                        account = account,
                        onDeleteClick = {accountToDelete = account},
                        onClick = {onAccountClick(account.id)}
                    )
                }
            }
        }
    }
}
