package com.example.postoffice.feature.presentation.make_list_screen.components

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.postoffice.feature.domain.model.EntryWithAccountName
import com.example.postoffice.ui.theme.accent
import com.example.postoffice.ui.theme.surface
import com.example.postoffice.ui.theme.text
import java.util.Locale

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun EntryItem(
    modifier : Modifier = Modifier,
    entryWithAccountName: EntryWithAccountName,
    cornerRadius : Dp = 16.dp,
    isSelected: Boolean,
    isSelectionMode: Boolean,
    onLongPress: () -> Unit,
    onCheckedChange: () -> Unit
    ){
    Row (
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth()
            .padding(8.dp)
    ){
        if (isSelectionMode) {
            Checkbox(
                checked = isSelected,
                onCheckedChange = { onCheckedChange() }
            )
        }
        Card (
            modifier = modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
                .combinedClickable (
                    onClick = { if (isSelectionMode) onCheckedChange() },
                    onLongClick = onLongPress
                ),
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
                        text = entryWithAccountName.accountName.uppercase(Locale.ROOT),
                        color = text,

                        fontSize = 20.sp,
                        modifier = Modifier.weight(1f), // 1. Tell it to take all available space
                        maxLines = 1,                    // 2. (Optional but recommended) Prevent wrapping
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = "₹${entryWithAccountName.dailyAmount}",
                        color = text,

                        fontSize = 20.sp
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Monthly Collection : ₹${entryWithAccountName.currMonthTotalDeposit}",
                    color = text,
                    fontWeight = FontWeight.Normal,
                    fontSize = 16.sp,
                    modifier = Modifier.padding(horizontal = 8.dp)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Installment Deposited : ${entryWithAccountName.instDeposited}",
                    color = text,
                    fontWeight = FontWeight.Normal,
                    fontSize = 16.sp,
                    modifier = Modifier.padding(horizontal = 8.dp)
                )
            }
        }
    }
}