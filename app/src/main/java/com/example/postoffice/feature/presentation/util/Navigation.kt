package com.example.postoffice.feature.presentation.util

import android.annotation.SuppressLint
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.postoffice.feature.presentation.add_edit_account_screen.AddEditAccountScreen
import com.example.postoffice.feature.presentation.add_edit_entry_screen.AddEditEntryScreen
import com.example.postoffice.feature.presentation.history_screen.HistoryScreen
import com.example.postoffice.feature.presentation.make_list_screen.EntryScreen
import com.example.postoffice.feature.presentation.manage_account_screen.AccountScreen
import com.example.postoffice.feature.presentation.view_account_screen.ViewAccountScreen

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen() {
    val navController = rememberNavController()
    Scaffold(
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination

                items.forEach { screen ->
                    NavigationBarItem(
                        icon = { Icon(screen.icon, contentDescription = null) },
                        label = { Text(screen.label) },
                        selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                        onClick = {
                            navController.navigate(screen.route) {
                                // Pop up to the start destination of the graph to
                                // avoid building up a large stack of destinations
                                // on the back stack as users select items
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                // Avoid multiple copies of the same destination when
                                // reselecting the same item
                                launchSingleTop = true
                                // Restore state when reselecting a previously selected item
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) {
        // 3. Set up the NavHost for screen content
        NavHost(navController, startDestination = BottomScreen.EntryScreen.route, modifier = Modifier.padding(bottom = it.calculateBottomPadding()-48.dp)) {
            composable(BottomScreen.EntryScreen.route) { EntryScreen(navController) }
            composable(BottomScreen.AccountListScreen.route) { AccountScreen(
                navController = navController,
                onAccountClick = {
                    navController.navigate(Screen.ViewAccountScreen.route + "?accountId=${it}")
                }
            )}
            composable(BottomScreen.HistoryScreen.route) { HistoryScreen() }
            composable(Screen.ViewAccountScreen.route + "?accountId={accountId}"){
                ViewAccountScreen(
                    navController = navController
                )
            }
            composable(Screen.AddEditEntryScreen.route + "?entryId={entryId}"){
                AddEditEntryScreen(navController = navController)
            }
            composable(Screen.AddEditAccountScreen.route + "?accountId={accountId}"){
                AddEditAccountScreen(navController = navController)
            }
        }
    }
}