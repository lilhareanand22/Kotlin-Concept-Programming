package collection.examplAll


fun main() {
    val products = listOf(
        Product("p1", "Laptop", 75000.0, true),
        Product("p2", "Mouse",  999.0,  true),
        Product("p3", "Desk",   15000.0, false)
    )

    val prices = listOf(75000.0, 999.0, 15000.0)
   println(prices.count() )                    // 3
    println(prices.count { it > 10000.0 } )     // 2
// sumOf — preferred over map{}.sum()
    println(products.sumOf { it.price })        // 90999.0
    println( products.maxByOrNull { it.price })  // Product("p1","Laptop",75000.0,...)
    println(products.minByOrNull { it.price })  // Product("p2","Mouse",999.0,...)
    println(prices.average())
    println(products.any  { it.isActive } )       // true  — at least one
    println(products.all  { it.isActive } )       // false — not all active
    println(products.none { it.price < 0 }) // true  — none have negative price
    println("-----------------Sorting-----------------")
    // sort ascending (natural order)
    println(products.sortedBy { it.price })
// [Mouse 999, Desk 15000, Laptop 75000]
// sort descending
    println( products.sortedByDescending { it.price })
// [Laptop 75000, Desk 15000, Mouse 999]
// multi-level sort: active first, then by price descending
    println( products.sortedWith(
        compareByDescending<Product> { it.isActive }
            .thenByDescending { it.price }
    ))
// Custom Comparator
    val comparator = Comparator<Product> { a, b ->
        when {
            a.isActive && !b.isActive ->  -1  // active items first
            !a.isActive && b.isActive ->   1
            else -> a.name.compareTo(b.name)  // then alphabetically
        }
    }
    println( products.sortedWith(comparator))
}

data class Product(val id: String, val name: String, val price: Double, val isActive: Boolean)