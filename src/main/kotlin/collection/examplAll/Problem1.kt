package collection.examplAll


// Problem: Given a list of products, find the top 3 most expensive products that are active and in stock. Print their name and price.
fun main() {
    val products = listOf(
        Devices("p1", "iPhone 15",   89999.0, 10, true),
        Devices("p2", "MacBook Pro", 199999.0, 0, true),  // out of stock
        Devices("p3", "Noise Buds",  1999.0,  50, true),
        Devices("p4", "Sony WH",     29999.0,  5, true),
        Devices("p5", "Old Phone",   4999.0,   2, false), // inactive
        Devices("p6", "Samsung S24", 79999.0,  8, true)

    )
    val top3 = products
        .filter { it.isActive && it.stock > 0}
        .sortedByDescending{it.price}
        .take(3)
        .map{"${it.name} -> ${it.price}"}
    top3.forEach { println(it) }
}

internal data class Devices(
    val id: String,
    val name: String,
    val price: Double,
    val stock: Int,
    val isActive: Boolean
)