package com.example.postoffice.feature.presentation

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.postoffice.feature.presentation.add_edit_account_screen.AddEditAccountScreen
import com.example.postoffice.feature.presentation.util.MainScreen
import com.example.postoffice.ui.theme.PostOfficeTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PostOfficeTheme {
                MainScreen()
            }
        }
    }
}
