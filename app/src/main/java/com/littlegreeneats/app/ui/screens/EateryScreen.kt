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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.littlegreeneats.app.AppViewModel
import com.littlegreeneats.app.data.MenuItem
import com.littlegreeneats.app.data.SampleData

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EateryScreen(vm: AppViewModel, id: String, onBack: () -> Unit, onCheckout: () -> Unit) {
    val eatery = SampleData.eatery(id)
    var showFullBlurb by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(eatery.name, style = MaterialTheme.typography.titleLarge) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "back")
                    }
                },
                actions = {
                    IconButton(onClick = { vm.toggleFavourite(eatery.id) }) {
                        Icon(
                            if (vm.isFavourite(eatery.id)) Icons.Default.Favorite
                            else Icons.Default.FavoriteBorder,
                            "favourite",
                            tint = if (vm.isFavourite(eatery.id)) MaterialTheme.colorScheme.error
                            else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            )
        },
        bottomBar = {
            if (vm.basket.isNotEmpty() && vm.basketEatery?.id == eatery.id) {
                Button(
                    onClick = onCheckout,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text("Arrange a booking · ${vm.basketCount()} items · $%.2f".format(vm.basketTotal()))
                }
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Default.Star, null,
                        tint = MaterialTheme.colorScheme.tertiary,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(4.dp))
                    Text("${eatery.rating}", style = MaterialTheme.typography.labelMedium)
                    Spacer(Modifier.width(12.dp))
                    Text(
                        "${eatery.cuisine} · ${eatery.area}",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            item {
                Row {
                    Tag("closes ${eatery.closing}")
                    Spacer(Modifier.width(8.dp))
                    Tag("${"%.1f".format(eatery.distanceKm)} km away")
                    Spacer(Modifier.width(8.dp))
                    Tag("up to ${eatery.bestDiscount}% off", highlight = true)
                }
            }
            item {
                Text("About", style = MaterialTheme.typography.titleMedium)
                Text(
                    if (showFullBlurb || eatery.blurb.length < 120) eatery.blurb
                    else eatery.blurb.take(120) + "…",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                if (eatery.blurb.length >= 120) {
                    Text(
                        if (showFullBlurb) "show less" else "show more…",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier
                            .padding(top = 2.dp)
                            .clickable { showFullBlurb = !showFullBlurb }
                    )
                }
            }
            item {
                Spacer(Modifier.height(4.dp))
                Text("Going cheap today", style = MaterialTheme.typography.titleMedium)
            }
            items(eatery.items) { item ->
                MenuRow(
                    item = item,
                    qty = vm.qtyOf(item),
                    onAdd = { vm.add(eatery, item) },
                    onRemove = { vm.remove(item) }
                )
            }
        }
    }
}

@Composable
private fun MenuRow(item: MenuItem, qty: Int, onAdd: () -> Unit, onRemove: () -> Unit) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(item.name, style = MaterialTheme.typography.titleMedium)
                    if (item.veg) {
                        Spacer(Modifier.width(6.dp))
                        Tag("Veg")
                    }
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        "$%.2f".format(item.dealPrice),
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        "$%.2f".format(item.price),
                        style = MaterialTheme.typography.bodyMedium,
                        textDecoration = TextDecoration.LineThrough,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.width(8.dp))
                    Tag("${item.left - qty} left")
                }
            }
            if (qty > 0) {
                FilledIconButton(
                    onClick = onRemove,
                    colors = IconButtonDefaults.filledIconButtonColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant,
                        contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                ) { Icon(Icons.Default.Remove, "remove") }
                Text(
                    "$qty",
                    modifier = Modifier.padding(horizontal = 8.dp),
                    style = MaterialTheme.typography.titleMedium
                )
            }
            FilledIconButton(onClick = onAdd, enabled = qty < item.left) {
                Icon(Icons.Default.Add, "add")
            }
        }
    }
}
