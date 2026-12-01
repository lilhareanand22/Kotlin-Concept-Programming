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
    countVehiclesAbove180Speed(vehicles)
    calculateTotalSpeed(vehicles)
    calculateAverageSpeed(vehicles)
    totalAge(vehicles)
}

fun totalAge(vehicles: List<Vehicle>) {
    val totalAge = vehicles.fold(0){
        total, vehicle -> total + vehicle.age
    }
    println(totalAge)
}

fun calculateAverageSpeed(vehicles: List<Vehicle>) {
    val averageSpeed = vehicles.map{
        it.topSpeed
    }.average()
    println(averageSpeed)
}

fun calculateTotalSpeed(vehicles: List<Vehicle>) {
   val totalSum = vehicles.sumOf{
       it.topSpeed
   }
   println(totalSum)
}

fun countVehiclesAbove180Speed(vehicles: List<Vehicle>) {
    val count = vehicles.count{
        it.topSpeed>180
    }
    println(count)
}
