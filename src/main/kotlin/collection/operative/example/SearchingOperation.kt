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
   findFastestVehicl(vehicles)
   checkWheatherVehiclesExceeds200(vehicles)
   checkWeatherVehiclesYooungerThan10(vehicles)

}

fun checkWeatherVehiclesYooungerThan10(vehicles: List<Vehicle>) {
    val result = vehicles.all {
        it.age < 10
    }
    println(result)
}

fun checkWheatherVehiclesExceeds200(vehicles: List<Vehicle>) {
    val result = vehicles.any {
        it.topSpeed > 200
    }
    println(result)
}

fun findFastestVehicl(vehicles: List<Vehicle>) {
    val result = vehicles.maxByOrNull{
        it.topSpeed
    }
    println("Fastest vehicle ${result}")
}

