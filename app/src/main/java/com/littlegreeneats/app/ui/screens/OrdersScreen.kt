package com.littlegreeneats.app.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.littlegreeneats.app.AppViewModel
import com.littlegreeneats.app.data.Booking

@Composable
fun OrdersScreen(vm: AppViewModel) {
    val active = vm.bookings.filter { !it.collected }
    val past = vm.bookings.filter { it.collected }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                "Bookings", style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }

        if (vm.bookings.isEmpty()) {
            item {
                Text(
                    "No bookings yet. Grab something before it gets binned!",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 16.dp)
                )
            }
        }

        items(active, key = { it.code }) { b ->
            BookingCard(b, onCollected = { vm.markCollected(b.code) })
        }

        if (past.isNotEmpty()) {
            item {
                Text(
                    "Collected",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
            items(past, key = { it.code }) { b ->
                CollectedCard(b, onRate = { stars -> vm.rate(b.code, stars) })
            }
        }
    }
}

@Composable
private fun BookingCard(b: Booking, onCollected: () -> Unit) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
    ) {
        Column(Modifier.padding(18.dp)) {
            Text(b.eateryName, style = MaterialTheme.typography.titleMedium)
            Text(
                "Pickup at ${b.slot}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(12.dp))
            Text(
                b.code,
                fontSize = 40.sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 6.sp,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
            Text(
                "show this at the counter",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
            Spacer(Modifier.height(12.dp))
            b.lines.forEach { line ->
                Row {
                    Text(
                        "${line.qty}x ${line.name}", Modifier.weight(1f),
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        "$%.2f".format(line.unitPrice * line.qty),
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
            if (b.note.isNotBlank()) {
                Spacer(Modifier.height(6.dp))
                Text(
                    "Note: ${b.note}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(Modifier.height(6.dp))
            Row {
                Text("Total", Modifier.weight(1f), fontWeight = FontWeight.Bold)
                Text("$%.2f".format(b.total), fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.height(12.dp))
            OutlinedButton(
                onClick = onCollected,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text("I've collected it")
            }
        }
    }
}

@Composable
private fun CollectedCard(b: Booking, onRate: (Int) -> Unit) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(b.eateryName, style = MaterialTheme.typography.titleMedium)
                    Text(
                        "saved $%.2f".format(b.saved),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Icon(Icons.Default.Check, null, tint = MaterialTheme.colorScheme.primary)
            }
            Spacer(Modifier.height(8.dp))
            Text(
                if (b.rating == null) "How was it?" else "You rated this",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Row {
                (1..5).forEach { star ->
                    Icon(
                        if (b.rating != null && star <= b.rating) Icons.Default.Star
                        else Icons.Default.StarBorder,
                        "rate $star",
                        tint = MaterialTheme.colorScheme.tertiary,
                        modifier = Modifier
                            .size(28.dp)
                            .clickable { onRate(star) }
                    )
                }
            }
        }
    }
}
