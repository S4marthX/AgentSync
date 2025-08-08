package com.example.postoffice.feature.presentation.history_screen

import android.content.Intent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Print
import androidx.compose.material3.ExperimentalMaterial3Api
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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.postoffice.feature.domain.util.DateConverter
import com.example.postoffice.feature.presentation.add_edit_entry_screen.UiEvent
import com.example.postoffice.feature.presentation.history_screen.components.DropdownMenuBox
import com.example.postoffice.feature.presentation.history_screen.components.HistoryEntryItem
import com.example.postoffice.ui.theme.text

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoryScreen(viewModel: HistoryViewModel = hiltViewModel()) {
    val months = listOf("01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12")
    val years = listOf("2023", "2024", "2025", "2026", "2027", "2028", "2029", "2030", "2031", "2032", "2033", "2034", "2035") // Make dynamic if needed

    var selectedMonth by remember { mutableStateOf("07") }
    var selectedYear by remember { mutableStateOf("2025") }

    val dates by viewModel.filteredDates.collectAsState()
    val entries by viewModel.EntriesForDate.collectAsState()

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
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "History",
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent
                ),
                actions = {
                    IconButton(
                        onClick = {
                            viewModel.onExportToPdfClick(
                                context = context,
                                accounts = entries
                            )
                        },
                        modifier = Modifier.padding(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Print,
                            contentDescription = "print"
                        )
                    }
                }
            )
        }
    ){
        Column (
            modifier = Modifier.padding(it)
        ){
            DropdownMenuBox(
                label = "Month", items = months, selected = selectedMonth
            ) { selectedMonth = it; viewModel.setMonthYear(it, selectedYear) }

            Spacer(modifier = Modifier.width(16.dp))

            DropdownMenuBox(
                label = "Year", items = years, selected = selectedYear
            ) { selectedYear = it; viewModel.setMonthYear(selectedMonth, it) }

            Row(modifier = Modifier.fillMaxSize()) {
                LazyColumn(modifier = Modifier.weight(1f)) {
                    items(dates) { date ->
                        Text(
                            text = DateConverter().convertDateFormat(date),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { viewModel.onDateSelected(date) }
                                .padding(16.dp)
                        )
                    }
                }
                LazyColumn(modifier = Modifier.weight(2f)) {
                    items(entries) { entry ->
                        HistoryEntryItem(
                            entry = entry
                        )
                    }
                }
            }
        }
    }
}