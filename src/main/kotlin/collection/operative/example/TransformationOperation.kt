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
    //
    println(vehicles.map { it.name })

    println("----------------------------")
    println(vehicles.mapIndexed { index, vehicle -> "${index + 1}. ${vehicle.name}" })
    println("----------------------------")
    getVehiclesByName(vehicles)
    println("----------------------------")
    getVehivlesWithIdAndName(vehicles)
    println("----------------------------")
    getVehiclesById(vehicles)
    println("----------------------------")
    getTransformAndRemovedNull(vehicles)
    println("----------------------------")

    val staff = listOf(
        Employee("Asha", "Pune", listOf("Kotlin", "SQL")),
        Employee("Ravi", "Delhi", listOf("Kotlin", "AWS")),
        Employee("Meera", "Pune", listOf("Figma"))
    )
    println(staff.map { it.skills })
// [[Kotlin, SQL], [Kotlin, AWS], [Figma]]
    println("----------------------------")
    println(staff.flatMap { it.skills })
// [Kotlin, SQL, Kotlin, AWS, Figma]

    val prices = mapOf("tea" to 10, "coffee" to 25)
    println("----------------------------")
    println(prices.mapKeys { (_,prices) -> prices*2 })
    println(prices.mapKeys { (name, _) -> name.uppercase() })
}

fun getTransformAndRemovedNull(vehicles: List<Vehicle>) {
    val result = vehicles.mapNotNull {
       if(it.topSpeed > 180) it.name else null
    }.forEach{
            name -> println(name)
    }
}

fun getVehiclesById(vehicles: List<Vehicle>) {
    val result = vehicles.associateBy{
        it.id
    }
    println("associated By: $result")
}

fun getVehivlesWithIdAndName(vehicles: List<Vehicle>) {
    val result = vehicles.associate{
        it.id to it.name
    }
    println("associate: $result")
    result.forEach { (id, name) ->
        println("ID: $id, Name: $name")
    }
}

fun getVehiclesByName(vehicles: List<Vehicle>) {
   val name = vehicles.map{
       it.name
   }
  name.forEach{
      name -> println(name)
  }
}

data class Employee(val name: String, val city: String, val skills: List<String>)

