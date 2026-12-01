package collection.operative.example

fun main() {
    val vehicles = listOf(
        Vehicle("1", "BMW", 3, 220),
        Vehicle("2", "Audi", 2, 200),
        Vehicle("3", "BMW", 4, 190),
        Vehicle("4", "Honda", 6, 160),
        Vehicle("5", "Tesla", 1, 250),
        Vehicle("6", "Toyota", 3, 170),
        Vehicle("7", "Audi", 5, 210)
    )
    val (fast, slow) = vehicles.partition {
        it.topSpeed > 180
    }
    println(fast)
    println(slow)

    val result = vehicles.chunked(2)
    println("chunk : result")

    val result1 = vehicles
        .map { it.topSpeed }
        .windowed(3)
    println("Whidow: $result1")
}