package com.littlegreeneats.app.data

//placeholder data until the backend is up
object SampleData {

    val eateries = listOf(
        Eatery(
            id = "swee-heng",
            name = "Swee Heng 1989 Classic",
            cuisine = "Bakery",
            area = "West Mall",
            rating = 4.5,
            closing = "9:30 PM",
            closeMins = 21 * 60 + 30,
            distanceKm = 0.8,
            halal = true,
            blurb = "Full fledge halal bakery chain known as Swee Heng Bakery in the late 80s. "
                + "Made its official debut at West Mall in 2014 and has since gained wide popularity "
                + "among Singaporeans. Unsold bakes go up here every evening.",
            items = listOf(
                MenuItem("sh1", "Chicken Floss Bread", 1.90, 1.20, 8),
                MenuItem("sh2", "Otah Bun", 2.20, 1.30, 5),
                MenuItem("sh3", "Butter Sugar Loaf", 3.80, 2.50, 3, veg = true),
                MenuItem("sh4", "Curry Chicken Puff", 2.00, 1.10, 6),
                MenuItem("sh5", "Kaya Bun", 1.60, 0.90, 7, veg = true)
            )
        ),
        Eatery(
            id = "uncle-lim",
            name = "Uncle Lim's Economy Rice",
            cuisine = "Hawker",
            area = "Bukit Batok",
            rating = 4.2,
            closing = "8:00 PM",
            closeMins = 20 * 60,
            distanceKm = 1.4,
            blurb = "2 meat 1 veg for less than a bubble tea. Uncle Lim cooks in big batches "
                + "so whatever is left after the dinner crowd goes cheap instead of into the bin.",
            items = listOf(
                MenuItem("ul1", "2 Meat 1 Veg Set", 5.50, 3.80, 7),
                MenuItem("ul2", "Sweet & Sour Pork Set", 6.00, 4.20, 4),
                MenuItem("ul3", "Steamed Egg + Rice", 3.50, 2.20, 5, veg = true),
                MenuItem("ul4", "Cabbage & Tofu Set", 4.00, 2.60, 3, veg = true)
            )
        ),
        Eatery(
            id = "kopi-corner",
            name = "Kopi & Toast Corner",
            cuisine = "Drinks",
            area = "Jurong East",
            rating = 4.7,
            closing = "7:30 PM",
            closeMins = 19 * 60 + 30,
            distanceKm = 2.1,
            halal = true,
            blurb = "Traditional kopitiam stall. Kaya toast sets and curry puffs left from the "
                + "afternoon rush get discounted an hour before closing.",
            items = listOf(
                MenuItem("kc1", "Kaya Toast Set", 4.80, 3.20, 6, veg = true),
                MenuItem("kc2", "Curry Puff (2pc)", 3.20, 1.90, 9),
                MenuItem("kc3", "Mee Siam", 4.50, 3.00, 2)
            )
        ),
        Eatery(
            id = "hana-sushi",
            name = "Hana Sushi Express",
            cuisine = "Japanese",
            area = "Clementi Mall",
            rating = 4.4,
            closing = "9:00 PM",
            closeMins = 21 * 60,
            distanceKm = 3.5,
            blurb = "Conveyor belt sushi made fresh through the day. Plates made after 7pm "
                + "can't be carried over to tomorrow, so they're listed here at a discount.",
            items = listOf(
                MenuItem("hs1", "Salmon Nigiri (4pc)", 6.80, 4.00, 5),
                MenuItem("hs2", "California Roll (8pc)", 7.50, 4.90, 3),
                MenuItem("hs3", "Chicken Katsu Bento", 9.90, 6.50, 4),
                MenuItem("hs4", "Tamago Nigiri (4pc)", 4.80, 2.80, 6, veg = true),
                MenuItem("hs5", "Inari (3pc)", 3.90, 2.20, 4, veg = true)
            )
        ),
        Eatery(
            id = "prata-house",
            name = "Al-Ameen Prata House",
            cuisine = "Indian",
            area = "Bukit Timah",
            rating = 4.3,
            closing = "11:00 PM",
            closeMins = 23 * 60,
            distanceKm = 4.2,
            halal = true,
            blurb = "Supper favourite. Pre-book your prata and curry before the late night "
                + "crowd cleans them out, or grab the day's extra dough at a discount.",
            items = listOf(
                MenuItem("ph1", "Plain Prata (3pc)", 3.60, 2.40, 10, veg = true),
                MenuItem("ph2", "Egg Prata (2pc)", 4.00, 2.80, 6, veg = true),
                MenuItem("ph3", "Mee Goreng", 5.50, 3.90, 3),
                MenuItem("ph4", "Dhal Curry Rice", 4.20, 2.80, 5, veg = true)
            )
        ),
        Eatery(
            id = "green-bowl",
            name = "Green Bowl Salads",
            cuisine = "Healthy",
            area = "One-North",
            rating = 4.6,
            closing = "6:30 PM",
            closeMins = 18 * 60 + 30,
            distanceKm = 5.0,
            blurb = "Office crowd salad bar. Prepped ingredients don't keep overnight — "
                + "build-your-own bowls go half price after 5.30pm.",
            items = listOf(
                MenuItem("gb1", "Signature Grain Bowl", 10.90, 5.90, 4, veg = true),
                MenuItem("gb2", "Caesar Salad", 8.90, 4.90, 3),
                MenuItem("gb3", "Fruit Cup", 4.50, 2.50, 8, veg = true)
            )
        ),
        Eatery(
            id = "nasi-padang-hj",
            name = "Hjh Rosnah Nasi Padang",
            cuisine = "Hawker",
            area = "Bedok Interchange",
            rating = 4.8,
            closing = "8:30 PM",
            closeMins = 20 * 60 + 30,
            distanceKm = 8.9,
            halal = true,
            blurb = "Third generation nasi padang stall. Rendang and sambal goreng are cooked "
                + "fresh daily and can't be reheated tomorrow, so evening portions go cheap.",
            items = listOf(
                MenuItem("np1", "Beef Rendang Set", 7.50, 5.00, 4),
                MenuItem("np2", "Ayam Bakar Set", 6.50, 4.30, 5),
                MenuItem("np3", "Sayur Lodeh + Rice", 4.50, 2.90, 6, veg = true),
                MenuItem("np4", "Begedil (3pc)", 2.40, 1.50, 8, veg = true)
            )
        ),
        Eatery(
            id = "wok-hei",
            name = "Wok Hei Zi Char",
            cuisine = "Chinese",
            area = "Toa Payoh",
            rating = 4.1,
            closing = "10:00 PM",
            closeMins = 22 * 60,
            distanceKm = 10.2,
            blurb = "Neighbourhood zi char. Prepped ingredients that won't survive the night "
                + "become discounted dishes after 9 — same wok, smaller bill.",
            items = listOf(
                MenuItem("wh1", "Hor Fun", 6.00, 4.00, 5),
                MenuItem("wh2", "Salted Egg Chicken Rice", 7.50, 5.20, 3),
                MenuItem("wh3", "Cai Fan Veg Trio", 4.00, 2.50, 6, veg = true)
            )
        ),
        Eatery(
            id = "daily-grind",
            name = "The Daily Grind",
            cuisine = "Cafe",
            area = "Tanjong Pagar",
            rating = 4.5,
            closing = "6:00 PM",
            closeMins = 18 * 60,
            distanceKm = 12.6,
            blurb = "Specialty coffee and bakes. Croissants and sandwiches baked each morning "
                + "are cleared out at closing rather than kept overnight.",
            items = listOf(
                MenuItem("dg1", "Ham & Cheese Croissant", 6.80, 3.90, 4),
                MenuItem("dg2", "Almond Croissant", 5.50, 3.00, 5, veg = true),
                MenuItem("dg3", "Banana Bread Slice", 4.20, 2.40, 6, veg = true),
                MenuItem("dg4", "Egg Mayo Sandwich", 6.00, 3.50, 3, veg = true)
            )
        ),
        Eatery(
            id = "thai-basil",
            name = "Thai Basil Express",
            cuisine = "Thai",
            area = "Ang Mo Kio",
            rating = 4.0,
            closing = "9:00 PM",
            closeMins = 21 * 60,
            distanceKm = 11.3,
            halal = true,
            blurb = "Fast Thai plates for the dinner rush. Curries are made in one big pot a "
                + "day — whatever's left after 8pm is yours at a discount.",
            items = listOf(
                MenuItem("tb1", "Green Curry Chicken Rice", 6.90, 4.50, 4),
                MenuItem("tb2", "Basil Minced Chicken Rice", 6.50, 4.20, 5),
                MenuItem("tb3", "Tofu Pad Thai", 6.00, 3.80, 3, veg = true),
                MenuItem("tb4", "Mango Sticky Rice", 4.80, 2.90, 4, veg = true)
            )
        )
    )

    val cuisines = listOf("All") + eateries.map { it.cuisine }.distinct().sorted()

    fun eatery(id: String) = eateries.first { it.id == id }

    val notifications = listOf(
        AppNote(
            "Swee Heng listed 8 new bakes",
            "Chicken floss bread and kaya buns just went up at 37% off. Closing 9.30pm.",
            "12 min ago"
        ),
        AppNote(
            "Closing soon near you",
            "Green Bowl Salads closes in under an hour — grain bowls at half price.",
            "48 min ago"
        ),
        AppNote(
            "Your favourite is back",
            "Hjh Rosnah Nasi Padang listed rendang sets again after selling out yesterday.",
            "2 hrs ago"
        ),
        AppNote(
            "You hit a milestone!",
            "10 meals rescued so far. That's roughly 25kg of CO₂e that never happened.",
            "yesterday"
        ),
        AppNote(
            "New stall on board",
            "The Daily Grind (Tanjong Pagar) now lists surplus croissants at closing time.",
            "2 days ago"
        )
    )
}
