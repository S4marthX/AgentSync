package com.example.postoffice.feature.presentation.make_list_screen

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Print
import androidx.compose.material.icons.outlined.Cancel
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.postoffice.feature.presentation.add_edit_entry_screen.UiEvent
import com.example.postoffice.feature.presentation.make_list_screen.components.DeleteEntriesDialog
import com.example.postoffice.feature.presentation.make_list_screen.components.EntryItem
import com.example.postoffice.feature.presentation.manage_account_screen.components.DeleteConfirmationDialog
import com.example.postoffice.feature.presentation.util.Screen
import com.example.postoffice.ui.theme.accent
import com.example.postoffice.ui.theme.primary
import com.example.postoffice.ui.theme.text
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun EntryScreen(
    navController: NavController,
    viewModel: EntryListViewModel = hiltViewModel()
){
    val state = viewModel.state.value
    val snackBarHostState = remember { SnackbarHostState() }

    var entriesToDelete by remember { mutableStateOf<List<Int>>(emptyList()) }

    if (entriesToDelete.isNotEmpty()){
        DeleteEntriesDialog(
            onDismissRequest = { entriesToDelete = emptyList() }, // Hide dialog on dismiss
            onConfirm = {
                viewModel.onEvent(EntryListEvent.DeleteMultipleEntries(entriesToDelete))
                entriesToDelete = emptyList() // Hide dialog after deletion
            }
        )
    }

    val scope = rememberCoroutineScope()

    val context = LocalContext.current

    LaunchedEffect(key1 = true) {
        viewModel.uiEvent.collect { event ->
            when(event){
                is UiEvent.PdfGenerated ->{
                    val sendIntent = Intent().apply {
                        action = Intent.ACTION_SEND
                        putExtra(Intent.EXTRA_STREAM, event.uri)
                        type = "application/pdf"
                        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                    }
                    // Use a chooser to let the user select an app
                    val shareIntent = Intent.createChooser(sendIntent, "Print or Share PDF")
                    context.startActivity(shareIntent)
                }
                else -> {
                    null
                }
            }
        }
    }

    Scaffold (
        floatingActionButton = {
            FloatingActionButton(onClick = {
                //navigate to add new entry screen
                navController.navigate(Screen.AddEditEntryScreen.route)
            },
                containerColor = primary
            ) {
                Icon(imageVector = Icons.Default.Add, contentDescription = "Add note", tint = Color.White)
            }
        },
        snackbarHost = {
            SnackbarHost(hostState = snackBarHostState)
        },
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Daily Entry"
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent
                ),
                actions = {
                    if (state.isSelectionMode){
                        IconButton(
                            onClick = {
                                viewModel.cancelSelection()
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Cancel,
                                contentDescription = "cancel",
                                tint = accent
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        IconButton(
                            onClick = {
                                entriesToDelete = state.selectedIds.toList()
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Delete,
                                contentDescription = "delete",
                                tint = accent
                            )
                        }
                    }
                    else{
                        IconButton(
                            onClick = {
                                viewModel.onExportToPdfClick(
                                    context = context,
                                    accounts = state.entries
                                )
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Print,
                                contentDescription = "print",
                                tint = accent
                            )
                        }
                    }
                }
            )
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(it)
        ) {
            Spacer(modifier = Modifier.height(16.dp))
            LazyColumn(
                modifier = Modifier.fillMaxSize()
            ) {
                items(state.entries) { entry ->
                    EntryItem(
                        entryWithAccountName = entry,
                        onCheckedChange = {
                            viewModel.onEvent(EntryListEvent.ToggleSelection(entry.entryId))
                        },
                        onLongPress = {
                            viewModel.enableSelectionMode()
                            viewModel.onEvent(EntryListEvent.ToggleSelection(entry.entryId))
                        },
                        isSelectionMode = state.isSelectionMode,
                        isSelected = state.selectedIds.contains(entry.entryId)
                    )
                }
            }
        }
    }
}



