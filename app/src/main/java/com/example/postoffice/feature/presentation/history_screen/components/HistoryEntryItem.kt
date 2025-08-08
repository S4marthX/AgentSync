package com.example.postoffice.feature.presentation.history_screen.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.postoffice.feature.domain.model.Entry
import com.example.postoffice.feature.domain.model.EntryWithAccountName
import com.example.postoffice.ui.theme.surface
import com.example.postoffice.ui.theme.text
import java.util.Locale

@Composable
fun HistoryEntryItem(
    modifier : Modifier = Modifier,
    entry : EntryWithAccountName,
    cornerRadius : Dp = 16.dp
){
    Card (
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(cornerRadius),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = surface)
    ) {
        Column {
            Row (
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ){
                Text(
                    text = entry.accountName.uppercase(Locale.ROOT),
                    color = text,
                    fontSize = 20.sp,
                    modifier = Modifier.weight(1f), // 1. Tell it to take all available space
                    maxLines = 1,                    // 2. (Optional but recommended) Prevent wrapping
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "₹${entry.dailyAmount}",
                    color = text,
                    fontSize = 20.sp
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Monthly Collection : ₹${entry.currMonthTotalDeposit}",
                color = text,
                fontWeight = FontWeight.Normal,
                fontSize = 16.sp,
                modifier = Modifier.padding(horizontal = 8.dp)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Installment Deposited : ${entry.instDeposited}",
                color = text,
                fontWeight = FontWeight.Normal,
                fontSize = 16.sp,
                modifier = Modifier.padding(horizontal = 8.dp)
            )
        }
    }
}