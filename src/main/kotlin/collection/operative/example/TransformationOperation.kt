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
    getVehiclesByName(vehicles)
    getVehivlesWithIdAndName(vehicles)
    getVehiclesById(vehicles)
    getTransformAndRemovedNull(vehicles)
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
    println(result)
}

fun getVehivlesWithIdAndName(vehicles: List<Vehicle>) {
    val result = vehicles.associate{
        it.id to it.name
    }
    println(result)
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
