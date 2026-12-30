package collection.operative.example


fun main() {
    val staff = listOf(
        Employee2("Asha", "Pune", 95_000),
        Employee2("Ravi", "Delhi", 120_000),
        Employee2("Meera", "Pune", 80_000),
        Employee2("Imran", "Delhi", 72_000)
    )
    val nums = listOf(5, 3, 8, 1, 8, 2)
    println(nums.sum())                        // 27
    println(nums.average())                    // 4.5
    println(nums.max())                        // 8
    println(nums.min())
    println(staff.sumOf { it.salary })
    println(staff.maxBy { it.salary }.name)
    println(staff.maxOf { it.salary })
    println(staff.minBy { it.salary }.name)
    println(listOf(1, 2, 3, 4).reduce { acc, n -> acc + n })
//    acc = 1            first item
//    1 + 2  → 3
//    3 + 3  → 6
//    6 + 4  → 10
 // fold
    println(listOf(1, 2, 3, 4).fold(100) { acc, n -> acc + n })   // 110
    val cart = listOf(Item("Pen", 10, 5), Item("Book", 2, 250), Item("Bag", 1, 900))
    println("Total Prices:${cart.sumOf { it.qty * it.price }}")
    println("Longest :${listOf("kiwi", "banana", "fig").maxBy { it.length }}")

    val transactions = listOf(500, -200, -1500, 300)

    val balances = transactions.runningFold(1000) { balance, transaction ->
        balance + transaction
    }

    println(balances.drop(1))

    val wentBelowZero = balances.any { it < 0 }

    println("Went below zero: $wentBelowZero")
}

data class Item(val name: String, val qty: Int, val price: Int)
private data class Employee2(val name: String, val city: String, val salary: Int)