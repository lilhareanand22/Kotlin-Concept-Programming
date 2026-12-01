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
    uinqueVehiclByName(vehicles)
    findCommonVehicles(vehicles)
}

fun findCommonVehicles(vehicles: List<Vehicle>) {
    val second = listOf("Audi", "Honda", "Tesla")
    val result = vehicles.map{it.name}intersect(second.toSet())
    println(result)
}

fun uinqueVehiclByName(vehicles: List<Vehicle>) {
    val result = vehicles.distinctBy{it.name}
    println(result)
}
