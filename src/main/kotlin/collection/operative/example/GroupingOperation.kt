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

    groupByName(vehicles)
    groupByNameAndCount(vehicles)
}

fun groupByNameAndCount(vehicles: List<Vehicle>) {
    val result = vehicles.groupingBy{it.name}.eachCount()
    println(result)
}

fun groupByName(vehicles: List<Vehicle>) {
    val result = vehicles.groupBy{it.name}
    println(result)
}
