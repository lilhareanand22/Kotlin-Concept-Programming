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
    getVehiclesWithSpeedGraterThan180(vehicles)
    getVehiclesWithIndex(vehicles)
}

fun getVehiclesWithIndex(vehicles: List<Vehicle>) {
    val result = vehicles.filterIndexed{
        index, vehicles -> index % 2 == 0 && vehicles.topSpeed > 180
    }
    result.forEach{ v ->
        println(v)
    }
}

fun getVehiclesWithSpeedGraterThan180(vehicles: List<Vehicle>) {
    val result = vehicles.filter {
        it.topSpeed > 180
    }.map{it.name}
    result.forEach{ v ->
        println(v)
    }
}



