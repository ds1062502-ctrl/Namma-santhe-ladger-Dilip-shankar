package com.nammasantheledger.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.CurrencyRupee
import androidx.compose.material.icons.rounded.Message
import androidx.compose.material.icons.rounded.East
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.nammasantheledger.data.model.CustomerEntity
import com.nammasantheledger.data.model.TransactionType
import com.nammasantheledger.data.model.TransactionWithCustomer
import com.nammasantheledger.ui.theme.Beige
import com.nammasantheledger.ui.theme.Clay
import com.nammasantheledger.ui.theme.DeepGreen
import com.nammasantheledger.ui.theme.SoftCardLilac
import com.nammasantheledger.ui.theme.WarmYellow
import com.nammasantheledger.utils.DateUtils

@Composable
fun GradientWelcomeCard(title: String, subtitle: String, amount: String? = null, modifier: Modifier = Modifier) {
    val cardShape = RoundedCornerShape(24.dp)
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = cardShape,
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Box(
            modifier = Modifier
                .clip(cardShape)
                .fillMaxWidth()
                .background(Brush.linearGradient(listOf(DeepGreen, Clay)))
                .padding(18.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(title, style = MaterialTheme.typography.titleLarge, color = Color.White, textAlign = TextAlign.Center)
                Text(
                    subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Beige,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    textAlign = TextAlign.Center
                )
                amount?.let {
                    Text(it, style = MaterialTheme.typography.titleLarge, color = WarmYellow, textAlign = TextAlign.Center)
                }
            }
        }
    }
}

@Composable
fun MetricCard(label: String, value: String, accent: Color, modifier: Modifier = Modifier.fillMaxWidth()) {
    ElevatedCard(
        modifier = modifier,
        colors = CardDefaults.elevatedCardColors(containerColor = Color.White),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Box(
                    modifier = Modifier
                        .size(10.dp)
                        .background(accent, CircleShape)
                )
                Text(label, style = MaterialTheme.typography.bodyMedium)
            }
            Text(value, style = MaterialTheme.typography.titleMedium, color = DeepGreen)
        }
    }
}

@Composable
fun QuickActionCard(label: String, description: String, onClick: () -> Unit, modifier: Modifier = Modifier.fillMaxWidth()) {
    ElevatedCard(
        modifier = modifier
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.elevatedCardColors(containerColor = SoftCardLilac)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(label, style = MaterialTheme.typography.titleMedium, color = DeepGreen)
                Text(description, style = MaterialTheme.typography.bodySmall, maxLines = 2, overflow = TextOverflow.Ellipsis)
            }
            Icon(Icons.Rounded.East, contentDescription = null, tint = Clay)
        }
    }
}

@Composable
fun CustomerCard(
    customer: CustomerEntity,
    onClick: () -> Unit,
    onReminderClick: () -> Unit,
    onCallClick: () -> Unit
) {
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(22.dp)
    ) {
        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(customer.name, style = MaterialTheme.typography.titleMedium, color = DeepGreen)
                    Text(customer.mobileNumber, style = MaterialTheme.typography.bodyMedium)
                }
                AssistChip(onClick = onClick, label = { Text("Rs ${customer.pendingBalance.toInt()} due") })
            }
            Text("${customer.shopName} | ${customer.villageName}", style = MaterialTheme.typography.bodyMedium)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Last: ${DateUtils.formatDateTime(customer.lastTransactionAt)}", style = MaterialTheme.typography.bodyMedium)
                Row {
                    IconButton(onClick = onReminderClick) {
                        Icon(Icons.Rounded.Message, contentDescription = "WhatsApp reminder", tint = DeepGreen)
                    }
                    IconButton(onClick = onCallClick) {
                        Icon(Icons.Rounded.Call, contentDescription = "Call", tint = Clay)
                    }
                }
            }
        }
    }
}

@Composable
fun TransactionCard(transaction: TransactionWithCustomer) {
    val color = if (transaction.type == TransactionType.CREDIT) Clay else DeepGreen
    val label = if (transaction.type == TransactionType.CREDIT) "Udari Added" else "Payment Received"
    ElevatedCard(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(22.dp)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(transaction.customerName, style = MaterialTheme.typography.titleMedium)
                Text("$label | ${transaction.note.ifBlank { "No note" }}", style = MaterialTheme.typography.bodyMedium)
                Text(DateUtils.formatDateTime(transaction.createdAt), style = MaterialTheme.typography.bodyMedium)
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Rounded.CurrencyRupee, contentDescription = null, tint = color)
                Text(
                    text = transaction.amount.toInt().toString(),
                    color = color,
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
}

@Composable
fun LedgerEntryCard(
    type: TransactionType,
    amount: Double,
    note: String,
    createdAt: Long,
    runningBalance: Double
) {
    ElevatedCard(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(22.dp)) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(if (type == TransactionType.CREDIT) "Credit" else "Payment", style = MaterialTheme.typography.titleMedium)
                Text("Rs ${amount.toInt()}", color = if (type == TransactionType.CREDIT) Clay else DeepGreen)
            }
            Text(note.ifBlank { "No notes added" }, style = MaterialTheme.typography.bodyMedium)
            Text(DateUtils.formatDateTime(createdAt), style = MaterialTheme.typography.bodyMedium)
            Spacer(Modifier.height(2.dp))
            Text("Running Balance: Rs ${runningBalance.toInt()}", color = DeepGreen, style = MaterialTheme.typography.labelLarge)
        }
    }
}
