package com.littlegreeneats.app.data

data class MenuItem(
    val id: String,
    val name: String,
    val price: Double,
    val dealPrice: Double,
    val left: Int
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
    val blurb: String,
    val items: List<MenuItem>
) {
    val bestDiscount: Int get() = items.maxOf { it.discountPct }
    val itemsLeft: Int get() = items.sumOf { it.left }
}

data class BasketLine(
    val eateryId: String,
    val item: MenuItem,
    var qty: Int
)

data class Booking(
    val code: String,
    val eateryName: String,
    val slot: String,
    val lines: List<Pair<MenuItem, Int>>,
    val total: Double,
    val saved: Double,
    var collected: Boolean = false
)
