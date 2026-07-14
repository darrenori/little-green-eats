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
            blurb = "Full fledge halal bakery chain known as Swee Heng Bakery in the late 80s. "
                + "Made its official debut at West Mall in 2014 and has since gained wide popularity "
                + "among Singaporeans. Unsold bakes go up here every evening.",
            items = listOf(
                MenuItem("sh1", "Chicken Floss Bread", 1.90, 1.20, 8),
                MenuItem("sh2", "Otah Bun", 2.20, 1.30, 5),
                MenuItem("sh3", "Butter Sugar Loaf", 3.80, 2.50, 3),
                MenuItem("sh4", "Curry Chicken Puff", 2.00, 1.10, 6)
            )
        ),
        Eatery(
            id = "uncle-lim",
            name = "Uncle Lim's Economy Rice",
            cuisine = "Hawker",
            area = "Bukit Batok",
            rating = 4.2,
            closing = "8:00 PM",
            blurb = "2 meat 1 veg for less than a bubble tea. Uncle Lim cooks in big batches "
                + "so whatever is left after the dinner crowd goes cheap instead of into the bin.",
            items = listOf(
                MenuItem("ul1", "2 Meat 1 Veg Set", 5.50, 3.80, 7),
                MenuItem("ul2", "Sweet & Sour Pork Set", 6.00, 4.20, 4),
                MenuItem("ul3", "Steamed Egg + Rice", 3.50, 2.20, 5)
            )
        ),
        Eatery(
            id = "kopi-corner",
            name = "Kopi & Toast Corner",
            cuisine = "Drinks",
            area = "Jurong East",
            rating = 4.7,
            closing = "7:30 PM",
            blurb = "Traditional kopitiam stall. Kaya toast sets and curry puffs left from the "
                + "afternoon rush get discounted an hour before closing.",
            items = listOf(
                MenuItem("kc1", "Kaya Toast Set", 4.80, 3.20, 6),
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
            blurb = "Conveyor belt sushi made fresh through the day. Plates made after 7pm "
                + "can't be carried over to tomorrow, so they're listed here at a discount.",
            items = listOf(
                MenuItem("hs1", "Salmon Nigiri (4pc)", 6.80, 4.00, 5),
                MenuItem("hs2", "California Roll (8pc)", 7.50, 4.90, 3),
                MenuItem("hs3", "Chicken Katsu Bento", 9.90, 6.50, 4),
                MenuItem("hs4", "Tamago Nigiri (4pc)", 4.80, 2.80, 6)
            )
        ),
        Eatery(
            id = "prata-house",
            name = "Al-Ameen Prata House",
            cuisine = "Indian",
            area = "Bukit Timah",
            rating = 4.3,
            closing = "11:00 PM",
            blurb = "Supper favourite. Pre-book your prata and curry before the late night "
                + "crowd cleans them out, or grab the day's extra dough at a discount.",
            items = listOf(
                MenuItem("ph1", "Plain Prata (3pc)", 3.60, 2.40, 10),
                MenuItem("ph2", "Egg Prata (2pc)", 4.00, 2.80, 6),
                MenuItem("ph3", "Mee Goreng", 5.50, 3.90, 3)
            )
        ),
        Eatery(
            id = "green-bowl",
            name = "Green Bowl Salads",
            cuisine = "Healthy",
            area = "One-North",
            rating = 4.6,
            closing = "6:30 PM",
            blurb = "Office crowd salad bar. Prepped ingredients don't keep overnight — "
                + "build-your-own bowls go half price after 5.30pm.",
            items = listOf(
                MenuItem("gb1", "Signature Grain Bowl", 10.90, 5.90, 4),
                MenuItem("gb2", "Caesar Salad", 8.90, 4.90, 3),
                MenuItem("gb3", "Fruit Cup", 4.50, 2.50, 8)
            )
        )
    )

    val cuisines = listOf("All") + eateries.map { it.cuisine }.distinct()

    fun eatery(id: String) = eateries.first { it.id == id }
}
