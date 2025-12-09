enum class Product(
    val title: String,
    val imgUri: String = "",
    val price: Float = 0.0f
) {
    SLICE_MARGHERITA(
        title = "Margherita",
        imgUri = "src/main/resources/drawable/margherita.jpg",
        price = 3.99f
    ),
    SLICE_PEPPERONI(
        title = "Pepperoni",
        imgUri = "src/main/resources/drawable/pepperoni.jpg",
        price = 3.99f
    ),
    SLICE_BUFFALOCHI(
        title = "Buffalo Chicken",
        imgUri = "src/main/resources/drawable/buffalo_chicken.png",
        price = 4.49f
    ),
    SLICE_4CHEESE(
        title = "4 Cheese",
        imgUri = "src/main/resources/drawable/4_cheese.png",
        price = 4.49f
    ),
    SLICE_CAPRESE(
        title = "Caprese",
        price = 4.49f
    ),
    SLICE_SWEETCHILI(
        title = "Sweet Chili Chicken",
        price = 4.49f
    )
}