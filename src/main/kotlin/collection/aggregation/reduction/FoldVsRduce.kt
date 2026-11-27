package collection.aggregation.reduction



fun main() {
    val prices = listOf(100.0, 200.0, 300.0, 400.0)

// reduce — uses first element as initial value
// ❌ Throws if list is empty!
    val total = prices.reduce { acc, price -> acc + price }   // 1000.0

    println(total)

// fold — provide explicit initial value
// ✅ Safe on empty lists
    val totalWithTax = prices.fold(0.0) { acc, price -> acc + price * 1.18 }
    println(totalWithTax)

// Real use: build a query string
    val filters = listOf("category=electronics", "brand=apple", "inStock=true")
    val query = filters.fold("?") { acc, filter -> "$acc$filter&" }
    println(query)
// "?category=electronics&brand=apple&inStock=true&"
}