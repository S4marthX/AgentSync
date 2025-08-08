package com.example.postoffice.feature.presentation.manage_account_screen.components

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.filled.Delete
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.postoffice.feature.domain.model.Account
import com.example.postoffice.feature.domain.model.EntryWithAccountName
import com.example.postoffice.ui.theme.accent
import com.example.postoffice.ui.theme.surface
import com.example.postoffice.ui.theme.text
import java.util.Locale

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun AccountItem(
    modifier : Modifier = Modifier,
    account : Account,
    onDeleteClick : () -> Unit,
    onClick: () -> Unit,
    cornerRadius : Dp = 16.dp
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable{onClick()},
        shape = RoundedCornerShape(cornerRadius),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = surface)
    ) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = account.name.uppercase(Locale.ROOT),
                    color = text,
                    fontSize = 20.sp,
                    modifier = Modifier.weight(1f), // 1. Tell it to take all available space
                    maxLines = 1,                    // 2. (Optional but recommended) Prevent wrapping
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "₹${account.instAmount}",
                    color = text,
                    fontSize = 20.sp
                )
            }
            Spacer(modifier = Modifier.height(4.dp))

            Row (
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ){
                IconButton(
                    modifier = Modifier.padding(4.dp),
                    onClick = { onDeleteClick() }
                ) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Edit Entry",
                        tint = accent
                    )
                }
            }
        }
    }
}
