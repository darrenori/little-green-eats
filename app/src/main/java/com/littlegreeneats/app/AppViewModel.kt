package com.littlegreeneats.app

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.littlegreeneats.app.data.BasketLine
import com.littlegreeneats.app.data.Booking
import com.littlegreeneats.app.data.Eatery
import com.littlegreeneats.app.data.MenuItem
import com.littlegreeneats.app.data.SampleData

class AppViewModel : ViewModel() {

    val basket = mutableStateListOf<BasketLine>()
    val bookings = mutableStateListOf<Booking>()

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

    fun placeBooking(slot: String): Booking {
        val eatery = basketEatery ?: error("empty basket")
        val booking = Booking(
            code = buildString {
                val chars = "ABCDEFGHJKMNPQRSTUVWXYZ23456789"
                repeat(5) { append(chars.random()) }
            },
            eateryName = eatery.name,
            slot = slot,
            lines = basket.map { it.item to it.qty },
            total = basketTotal(),
            saved = basketSavings()
        )
        bookings.add(0, booking)
        basket.clear()
        return booking
    }

    fun markCollected(booking: Booking) {
        val i = bookings.indexOf(booking)
        if (i >= 0) bookings[i] = booking.copy(collected = true)
    }

    //rough estimate, ~2.5kg co2e per rescued meal
    fun mealsRescued() = bookings.filter { it.collected }.sumOf { b -> b.lines.sumOf { it.second } }
    fun moneySaved() = bookings.filter { it.collected }.sumOf { it.saved }
    fun co2Avoided() = mealsRescued() * 2.5
}
