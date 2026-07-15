package com.littlegreeneats.app.data

import kotlinx.serialization.Serializable

data class MenuItem(
    val id: String,
    val name: String,
    val price: Double,
    val dealPrice: Double,
    val left: Int,
    val veg: Boolean = false
) {
    val discountPct: Int get() = (100 - dealPrice / price * 100).toInt()
}

data class Eatery(
    val id: String,
    val name: String,
    val cuisine: String,
    val area: String,
    val rating: Double,
    val closing: String,
    val closeMins: Int, //minutes from midnight, for sorting
    val distanceKm: Double,
    val halal: Boolean = false,
    val blurb: String,
    val items: List<MenuItem>
) {
    val bestDiscount: Int get() = items.maxOf { it.discountPct }
    val itemsLeft: Int get() = items.sumOf { it.left }
    val hasVeg: Boolean get() = items.any { it.veg }
}

data class BasketLine(
    val eateryId: String,
    val item: MenuItem,
    val qty: Int
)

@Serializable
data class OrderLine(
    val name: String,
    val qty: Int,
    val unitPrice: Double
)

@Serializable
data class Booking(
    val code: String,
    val eateryName: String,
    val slot: String,
    val lines: List<OrderLine>,
    val total: Double,
    val saved: Double,
    val note: String = "",
    val placedAt: Long,
    val collected: Boolean = false,
    val rating: Int? = null
)

@Serializable
data class Profile(
    val name: String = "",
    val diet: String = "none" //none, halal, veg
)

data class AppNote(
    val title: String,
    val body: String,
    val time: String
)
