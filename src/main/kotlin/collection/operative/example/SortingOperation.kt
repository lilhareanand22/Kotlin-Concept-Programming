package collection.operative.example

import kotlin.collections.sortedWith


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
    getVehiclesSortedByTopSpeed(vehicles)
    getVehiclesSortedByTopSpeedDescendingOrder(vehicles)
    getVehiclesSortBySpeedThenAge(vehicles)
}

fun getVehiclesSortBySpeedThenAge(vehicles: List<Vehicle>) {
    val result = vehicles.sortedWith(
        compareByDescending<Vehicle>{
            it.topSpeed
        }.thenBy{it.age}
    ).forEach{
        vehicles -> println(vehicles)
    }
}

fun getVehiclesSortedByTopSpeedDescendingOrder(vehicles: List<Vehicle>) {
    val result = vehicles.sortedByDescending {
        it.topSpeed
    }.forEach{
            vehicles -> println(vehicles)
    }
    println()
}

fun getVehiclesSortedByTopSpeed(vehicles: List<Vehicle>) {
    val result = vehicles.sortedBy{
        it.topSpeed
    }.forEach{
        vehicles -> println(vehicles)
    }
    println()
}
