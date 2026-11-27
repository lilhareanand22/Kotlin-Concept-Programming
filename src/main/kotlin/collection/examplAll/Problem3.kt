package collection.examplAll



fun main() {
    val vehicles = listOf(
        Vehicle("1", "BMW", 3, 220),
        Vehicle("2", "Audi", 4, 200),
        Vehicle("3", "BMW", 2, 210),
        Vehicle("4", "Honda", 6, 160),
        Vehicle("5", "Toyota", 3, 190),
        Vehicle("6", "Audi", 2, 230),
        Vehicle("7", "Tesla", 7, 250)
    )
 val filterVehicle = filterVehicle(vehicles)
    filterVehicle.forEach { vehicle -> println(vehicle.name) }

 val result = vehicles.filterVehicles()
 result.forEach{ println(it.name)}

    val result1 = vehicles.filterVehicles(
        minTopSpeed = 180,
        maxAge = 5
    )

    result1.forEach{ println(it.name)}
    val result2 = vehicles.filtervehicles{
        it.topSpeed > 180 && it.age < 5
    }
    result2.forEach{ println(it.name)}

    val result3 = vehicles.filterVehicles {
        it.topSpeed > 180 && it.age < 5
    }

    result3.forEach {
        println(it.name)
    }
}

//Q1. filter vehicles name which top speed is more than 180, and age is less then 5
fun filterVehicle(vehicles:List<Vehicle>) : List<Vehicle> {
    return vehicles.filter{ it.topSpeed > 180 && it.age < 5}
}

//Q2.how to make this function is as an extension for List of Vehicles class.

fun List<Vehicle>.filterVehicles(): List<Vehicle> {
    return this.filter{
        it.topSpeed > 100 && it.age < 5
    }
}

// Q3. Make this function dynamic to accept top speed and age as a parameter
fun List<Vehicle>.filterVehicles(
    minTopSpeed:Int,
    maxAge: Int
):List<Vehicle> {
  return this.filter {
      it.topSpeed > minTopSpeed  && it.age < maxAge
  }
}

// Q4. make this function higher order function to accept predicate or function as a parameter
fun List<Vehicle>.filtervehicles(
    predicate: (Vehicle) ->Boolean
) : List<Vehicle> {
   return this.filter(predicate)
}

// Q5. Remove duplicate vehicles name in the function.
fun List<Vehicle>.filterVehicles(
    predicate: (Vehicle) -> Boolean
): List<Vehicle> {

    return this
        .filter(predicate)
        .distinctBy { it.name }
}
data class Vehicle(
    val id: String,
    val name: String,
    val age: Int,
    val topSpeed: Int
)