package com.example.postoffice.feature.presentation.util

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.History
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String) {
    data object AddEditEntryScreen : Screen("add_edit_entry_screen")
    data object AddEditAccountScreen : Screen("add_edit_account_screen")
    data object ViewAccountScreen : Screen("view_account_screen")
}

sealed class BottomScreen(val route: String, val label: String, val icon: ImageVector) {
    object AccountListScreen : BottomScreen("account_list_screen", "Accounts", Icons.Default.AccountBox)
    object EntryScreen : BottomScreen("entry_screen", "Entry", Icons.Default.EditNote)
    object HistoryScreen : BottomScreen("history_screen", "History", Icons.Default.History)
}

val items = listOf(
    BottomScreen.AccountListScreen,
    BottomScreen.EntryScreen,
    BottomScreen.HistoryScreen
)