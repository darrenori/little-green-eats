package com.littlegreeneats.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.littlegreeneats.app.AppViewModel
import java.time.LocalTime
import java.time.format.DateTimeFormatter

//next few half hour pickup slots from now
private fun pickupSlots(): List<String> {
    val fmt = DateTimeFormatter.ofPattern("h:mm a")
    val now = LocalTime.now()
    var slot = now.withMinute(if (now.minute < 30) 30 else 0).withSecond(0).withNano(0)
    if (now.minute >= 30) slot = slot.plusHours(1)
    return (0 until 4).map { slot.plusMinutes(30L * it).format(fmt) }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BasketScreen(vm: AppViewModel, onBack: () -> Unit, onBooked: () -> Unit) {
    val slots = remember { pickupSlots() }
    var picked by remember { mutableStateOf(slots.first()) }
    var note by remember { mutableStateOf("") }
    val eatery = vm.basketEatery

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Your booking") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "back")
                    }
                }
            )
        },
        bottomBar = {
            if (eatery != null) {
                Button(
                    onClick = {
                        vm.placeBooking(picked, note)
                        onBooked()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text("Confirm booking · $%.2f".format(vm.basketTotal()))
                }
            }
        }
    ) { padding ->
        if (eatery == null) {
            Column(
                Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(24.dp)
            ) {
                Text("Basket is empty", style = MaterialTheme.typography.titleMedium)
                Text(
                    "Add something from a stall first",
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            return@Scaffold
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                Text(eatery.name, style = MaterialTheme.typography.titleLarge)
                Text(
                    "Pick up from ${eatery.area} before ${eatery.closing}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            items(vm.basket.toList()) { line ->
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(Modifier.weight(1f)) {
                            Text(line.item.name, style = MaterialTheme.typography.titleMedium)
                            Text(
                                "$%.2f each".format(line.item.dealPrice),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        IconButton(onClick = { vm.remove(line.item) }) {
                            Icon(Icons.Default.Remove, "less")
                        }
                        Text("${line.qty}", style = MaterialTheme.typography.titleMedium)
                        IconButton(
                            onClick = { vm.add(eatery, line.item) },
                            enabled = line.qty < line.item.left
                        ) {
                            Icon(Icons.Default.Add, "more")
                        }
                    }
                }
            }

            item {
                Text("Pickup time", style = MaterialTheme.typography.titleMedium)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    slots.forEach { s ->
                        FilterChip(selected = picked == s, onClick = { picked = s }, label = { Text(s) })
                    }
                }
            }

            item {
                OutlinedTextField(
                    value = note,
                    onValueChange = { note = it.take(140) },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Note for the stall (optional)") },
                    placeholder = { Text("e.g. less spicy, coming at 8.15") },
                    shape = RoundedCornerShape(16.dp),
                    minLines = 2
                )
            }

            item {
                HorizontalDivider()
                Row(Modifier.padding(top = 8.dp)) {
                    Text("Total", Modifier.weight(1f))
                    Text("$%.2f".format(vm.basketTotal()), fontWeight = FontWeight.Bold)
                }
                Row {
                    Text(
                        "You're saving",
                        Modifier.weight(1f),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        "$%.2f".format(vm.basketSavings()),
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                Spacer(Modifier.height(8.dp))
                Text(
                    "Pay at the stall when you collect. Show your booking code at the counter.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
