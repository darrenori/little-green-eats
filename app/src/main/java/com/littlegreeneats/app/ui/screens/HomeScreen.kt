package com.littlegreeneats.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Sort
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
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
import com.littlegreeneats.app.data.Eatery
import com.littlegreeneats.app.data.SampleData

private val sortOptions = listOf(
    "recommended" to "Recommended",
    "discount" to "Biggest discount",
    "closing" to "Closing soon",
    "nearest" to "Nearest"
)

@Composable
fun HomeScreen(
    vm: AppViewModel,
    onOpenEatery: (String) -> Unit,
    onOpenNotifications: () -> Unit
) {
    var query by remember { mutableStateOf("") }
    var cuisine by remember { mutableStateOf("All") }
    var sort by remember { mutableStateOf("recommended") }
    var sortMenuOpen by remember { mutableStateOf(false) }
    var favsOnly by remember { mutableStateOf(false) }
    var halalOnly by remember { mutableStateOf(false) }
    var vegOnly by remember { mutableStateOf(false) }

    val filtered = SampleData.eateries.filter { e ->
        (cuisine == "All" || e.cuisine == cuisine) &&
            (!favsOnly || vm.isFavourite(e.id)) &&
            (!halalOnly || e.halal) &&
            (!vegOnly || e.hasVeg) &&
            (query.isBlank() || e.name.contains(query, ignoreCase = true) ||
                e.area.contains(query, ignoreCase = true) ||
                e.items.any { it.name.contains(query, ignoreCase = true) })
    }

    val shown = when (sort) {
        "discount" -> filtered.sortedByDescending { it.bestDiscount }
        "closing" -> filtered.sortedBy { it.closeMins }
        "nearest" -> filtered.sortedBy { it.distanceKm }
        else -> filtered.sortedByDescending { it.rating }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(
                        "Hey ${vm.profile.name.substringBefore(" ")} 👋",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        "Shrink food waste. Fill your wallet.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                IconButton(onClick = onOpenNotifications) {
                    Icon(Icons.Default.Notifications, "notifications")
                }
                Box {
                    IconButton(onClick = { sortMenuOpen = true }) {
                        Icon(Icons.Default.Sort, "sort")
                    }
                    DropdownMenu(expanded = sortMenuOpen, onDismissRequest = { sortMenuOpen = false }) {
                        sortOptions.forEach { (key, label) ->
                            DropdownMenuItem(
                                text = {
                                    Text(
                                        label,
                                        fontWeight = if (sort == key) FontWeight.Bold else FontWeight.Normal
                                    )
                                },
                                onClick = {
                                    sort = key
                                    sortMenuOpen = false
                                }
                            )
                        }
                    }
                }
            }
        }

        item {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Search stalls, dishes or areas") },
                leadingIcon = { Icon(Icons.Default.Search, null) },
                singleLine = true,
                shape = RoundedCornerShape(16.dp)
            )
        }

        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    FilterChip(
                        selected = favsOnly,
                        onClick = { favsOnly = !favsOnly },
                        label = { Text("Favourites") },
                        leadingIcon = {
                            Icon(Icons.Default.Favorite, null, Modifier.size(16.dp))
                        }
                    )
                }
                item {
                    FilterChip(
                        selected = halalOnly,
                        onClick = { halalOnly = !halalOnly },
                        label = { Text("Halal") }
                    )
                }
                item {
                    FilterChip(
                        selected = vegOnly,
                        onClick = { vegOnly = !vegOnly },
                        label = { Text("Veg options") }
                    )
                }
            }
        }

        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(SampleData.cuisines) { c ->
                    FilterChip(
                        selected = cuisine == c,
                        onClick = { cuisine = c },
                        label = { Text(c) }
                    )
                }
            }
        }

        items(shown) { eatery ->
            EateryCard(
                eatery,
                favourite = vm.isFavourite(eatery.id),
                onToggleFavourite = { vm.toggleFavourite(eatery.id) },
                onClick = { onOpenEatery(eatery.id) }
            )
        }

        if (shown.isEmpty()) {
            item {
                Text(
                    "Nothing matches that, try loosening the filters",
                    modifier = Modifier.padding(top = 32.dp),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun EateryCard(
    eatery: Eatery,
    favourite: Boolean,
    onToggleFavourite: () -> Unit,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(Modifier.padding(start = 16.dp, end = 8.dp, top = 10.dp, bottom = 16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(eatery.name, style = MaterialTheme.typography.titleMedium)
                    Text(
                        "${eatery.cuisine} · ${eatery.area} · ${"%.1f".format(eatery.distanceKm)} km",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                IconButton(onClick = onToggleFavourite) {
                    Icon(
                        if (favourite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        "favourite",
                        tint = if (favourite) MaterialTheme.colorScheme.error
                        else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Tag("up to ${eatery.bestDiscount}% off", highlight = true)
                if (eatery.halal) {
                    Spacer(Modifier.width(6.dp))
                    Tag("Halal")
                }
                if (eatery.hasVeg) {
                    Spacer(Modifier.width(6.dp))
                    Tag("Veg")
                }
            }
            Spacer(Modifier.size(10.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    Icons.Default.Star, null,
                    tint = MaterialTheme.colorScheme.tertiary,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(Modifier.width(4.dp))
                Text("${eatery.rating}", style = MaterialTheme.typography.labelMedium)
                Spacer(Modifier.width(12.dp))
                Icon(
                    Icons.Default.Schedule, null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(Modifier.width(4.dp))
                Text(
                    "till ${eatery.closing}",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.weight(1f))
                Text(
                    "${eatery.itemsLeft} left",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(end = 8.dp)
                )
            }
        }
    }
}

@Composable
fun Tag(text: String, highlight: Boolean = false) {
    val bg = if (highlight) MaterialTheme.colorScheme.primary
    else MaterialTheme.colorScheme.surfaceVariant
    val fg = if (highlight) MaterialTheme.colorScheme.onPrimary
    else MaterialTheme.colorScheme.onSurfaceVariant
    Text(
        text,
        style = MaterialTheme.typography.labelSmall,
        color = fg,
        modifier = Modifier
            .background(bg, RoundedCornerShape(10.dp))
            .padding(horizontal = 8.dp, vertical = 4.dp)
    )
}
