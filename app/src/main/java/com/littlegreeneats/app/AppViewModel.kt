package com.littlegreeneats.app

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.littlegreeneats.app.data.BasketLine
import com.littlegreeneats.app.data.Booking
import com.littlegreeneats.app.data.Eatery
import com.littlegreeneats.app.data.LocalStore
import com.littlegreeneats.app.data.MenuItem
import com.littlegreeneats.app.data.OrderLine
import com.littlegreeneats.app.data.Profile
import com.littlegreeneats.app.data.SampleData
import kotlinx.coroutines.launch

class AppViewModel(app: Application) : AndroidViewModel(app) {

    private val store = LocalStore(app)

    var loaded by mutableStateOf(false)
        private set
    var profile by mutableStateOf(Profile())
        private set
    var themeMode by mutableStateOf("system") //system, light, dark
        private set

    val basket = mutableStateListOf<BasketLine>()
    val bookings = mutableStateListOf<Booking>()
    val favourites = mutableStateListOf<String>()

    init {
        viewModelScope.launch {
            profile = store.loadProfile()
            themeMode = store.loadTheme()
            bookings.addAll(store.loadBookings())
            favourites.addAll(store.loadFavourites())
            loaded = true
        }
    }

    val onboarded: Boolean get() = profile.name.isNotBlank()

    fun completeOnboarding(name: String, diet: String) {
        profile = Profile(name.trim(), diet)
        viewModelScope.launch { store.saveProfile(profile) }
    }

    fun updateDiet(diet: String) {
        profile = profile.copy(diet = diet)
        viewModelScope.launch { store.saveProfile(profile) }
    }

    fun setTheme(mode: String) {
        themeMode = mode
        viewModelScope.launch { store.saveTheme(mode) }
    }

    fun signOut() {
        viewModelScope.launch { store.clearAll() }
        basket.clear()
        bookings.clear()
        favourites.clear()
        profile = Profile()
        themeMode = "system"
    }

    //favourites

    fun isFavourite(id: String) = id in favourites

    fun toggleFavourite(id: String) {
        if (id in favourites) favourites.remove(id) else favourites.add(id)
        viewModelScope.launch { store.saveFavourites(favourites.toSet()) }
    }

    //basket

    val basketEatery: Eatery?
        get() = basket.firstOrNull()?.let { SampleData.eatery(it.eateryId) }

    fun qtyOf(item: MenuItem) = basket.firstOrNull { it.item.id == item.id }?.qty ?: 0

    fun add(eatery: Eatery, item: MenuItem) {
        //one stall per booking, same as the real apps
        if (basket.isNotEmpty() && basket[0].eateryId != eatery.id) basket.clear()
        val line = basket.firstOrNull { it.item.id == item.id }
        when {
            line == null -> basket.add(BasketLine(eatery.id, item, 1))
            line.qty < item.left -> {
                val i = basket.indexOf(line)
                basket[i] = line.copy(qty = line.qty + 1)
            }
        }
    }

    fun remove(item: MenuItem) {
        val line = basket.firstOrNull { it.item.id == item.id } ?: return
        if (line.qty <= 1) basket.remove(line)
        else basket[basket.indexOf(line)] = line.copy(qty = line.qty - 1)
    }

    fun basketTotal() = basket.sumOf { it.item.dealPrice * it.qty }
    fun basketSavings() = basket.sumOf { (it.item.price - it.item.dealPrice) * it.qty }
    fun basketCount() = basket.sumOf { it.qty }

    //bookings

    fun placeBooking(slot: String, note: String): Booking {
        val eatery = basketEatery ?: error("empty basket")
        val booking = Booking(
            code = buildString {
                val chars = "ABCDEFGHJKMNPQRSTUVWXYZ23456789"
                repeat(5) { append(chars.random()) }
            },
            eateryName = eatery.name,
            slot = slot,
            lines = basket.map { OrderLine(it.item.name, it.qty, it.item.dealPrice) },
            total = basketTotal(),
            saved = basketSavings(),
            note = note.trim(),
            placedAt = System.currentTimeMillis()
        )
        bookings.add(0, booking)
        basket.clear()
        persistBookings()
        return booking
    }

    fun markCollected(code: String) {
        val i = bookings.indexOfFirst { it.code == code }
        if (i >= 0) {
            bookings[i] = bookings[i].copy(collected = true)
            persistBookings()
        }
    }

    fun rate(code: String, stars: Int) {
        val i = bookings.indexOfFirst { it.code == code }
        if (i >= 0) {
            bookings[i] = bookings[i].copy(rating = stars)
            persistBookings()
        }
    }

    private fun persistBookings() {
        viewModelScope.launch { store.saveBookings(bookings.toList()) }
    }

    //impact, rough estimate of ~2.5kg co2e per rescued meal

    fun mealsRescued() = bookings.filter { it.collected }.sumOf { b -> b.lines.sumOf { it.qty } }
    fun moneySaved() = bookings.filter { it.collected }.sumOf { it.saved }
    fun co2Avoided() = mealsRescued() * 2.5

    fun ecoLevel(): String {
        val m = mealsRescued()
        return when {
            m >= 30 -> "Forest Guardian"
            m >= 15 -> "Young Tree"
            m >= 5 -> "Sapling"
            else -> "Sprout"
        }
    }

    fun nextLevelAt(): Int {
        val m = mealsRescued()
        return when {
            m >= 30 -> 30
            m >= 15 -> 30
            m >= 5 -> 15
            else -> 5
        }
    }
}
