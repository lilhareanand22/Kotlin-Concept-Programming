package collection.operative.example


fun main() {

    val vehicles = getVehicles()
 //Get unique names of fast and newer vehicles
  val  result = vehicles
      .filter{ it.topSpeed>180 && it.age <5}
      .map{it.name}
      .distinct()
    println("1. Fast and new vehicles: $result")

 // Get names of vehicles whose age is less than or equal to 5, excluding Honda.
    val result1 = vehicles
        .filter{it.age<= 5}
        .filterNot{it.name =="Honda"}
        .map{it.name}
    println("2. Eligible vehicles: $result1")
  //Display the three vehicles with the highest top speed.
   val result2 = vehicles
       .sortedByDescending{it.topSpeed}
       .map{it.name}
       .take(3)
    println("3. Top 3 fastest vehicles: $result2")

   //Group vehicles having the same age.
   val result3 = vehicles.groupBy{it.age}
    println("4. Vehicles grouped by age: $result3")

  //Find how many vehicles exist for each brand
  val result4 = vehicles
      .groupingBy{it.name}
      .eachCount()
    println("5. Brand count: $result4")
// Find the vehicle with the highest speed for every brand.
  val result5 = vehicles
      .groupBy{it.name}
      .mapValues{(_, valueList) ->
          valueList.maxByOrNull{it.topSpeed}
      }
    println("6. Fastest vehicle by brand: $result5")
  // Calculate the average top speed of vehicles belonging to each brand.
    val result6 = vehicles
        .groupBy{it.name}
        .mapValues { (_, valueList) ->
            valueList.map { it.topSpeed }.average()
        }
    println("7. Average speed by brand: $result6")

  // Separate vehicles into two lists based on whether their speed is greater than 180.
  val(fastVehicles, slowVehicles) = vehicles.partition {
      it.topSpeed>180
  }
    println("8. Fast vehicles: ${fastVehicles.map { it.name }}")
    println("8. Slow vehicles: ${slowVehicles.map { it.name }}")

  //Create a Map where vehicle ID is the key and the complete Vehicle object is the value.

  val result7 = vehicles.associateBy{
      it.id
  }

    println("9. Vehicles by ID: $result7")

  //Create a Map containing vehicle ID and name only.
  val result8 = vehicles.associate{
      it.id to it.name
  }
    println("10. ID to name: $result8")

  //Extract names of vehicles that have speed above 200, ignoring null results.
  val result9 = vehicles.mapNotNull{
      if(it.topSpeed>200)it.name else null
  }.distinct()
    println("11. High-speed vehicle names: $result9")

  //Find the vehicle having the second-highest top speed.
  val result10 = vehicles
      .sortedByDescending{it.topSpeed}
      .drop(1)
      .firstOrNull()
    println("11. High-speed vehicle names: $result10")

 //Count vehicles whose age is less than 5 and speed is greater than 180
  val result11 = vehicles
      .filter {
          it.age < 5 && it.topSpeed > 180
      }
      .count()
    println("13. Matching vehicle count: $result11")
  //Keep one vehicle per brand, then sort the selected vehicles by speed descending.
  val result12 = vehicles
      .distinctBy{it.name}
      .sortedByDescending{it.topSpeed}
      .map{it.name}

    println("14. Unique brands by speed: $result12")
  //Calculate the combined top speed of all vehicles whose speed exceeds 180
  val result13 = vehicles
      .filter{it.topSpeed>180}
      .sumOf { it.topSpeed}
    println("15. Total speed of fast vehicles: $result13")

 //Calculate the average speed of vehicles with age less than 3.
  val result14 = vehicles
      .filter{it.age<3}
      .map{it.topSpeed}
      .average()
    println("16. Average speed of new vehicles: $result14")
//Combine vehicle names with their respective maintenance costs.
    val names = vehicles.take(3).map { it.name }
    val maintenanceCosts = listOf(15000, 20000, 18000)

    val result15 = names.zip(maintenanceCosts)

    println("17. Vehicle maintenance costs: $result15")

 //Find which vehicle brands exist in both collections
    val availableBrands = vehicles
        .map { it.name }
        .toSet()

    val preferredBrands = setOf("BMW", "Audi", "Mercedes")
    val result16 = availableBrands.intersect(preferredBrands)

    println("18. Common brands: $result16")

    //Calculate the average speed for every consecutive group of three vehicles
    val result17 = vehicles
        .map{it.topSpeed}
        .windowed(3)
        .map{group ->group.average()}
    println("19. Average speed windows: $result17")

    //Find the first three unique brand names among vehicles whose speed is greater than 180.
    val result18 = vehicles
        .asSequence()
        .filter { it.topSpeed > 180 }
        .map { it.name }
        .distinct()
        .take(3)
        .toList()

    println("20. First three unique fast brands: $result18")
}


fun getVehicles(): List<Vehicle> {
    return listOf(
        Vehicle("1", "BMW", 3, 220),
        Vehicle("2", "Audi", 2, 200),
        Vehicle("3", "BMW", 4, 190),
        Vehicle("4", "Honda", 6, 160),
        Vehicle("5", "Tesla", 1, 250),
        Vehicle("6", "Toyota", 3, 170),
        Vehicle("7", "Audi", 5, 210),
        Vehicle("8", "Tesla", 2, 240),
        Vehicle("9", "Honda", 2, 190),
        Vehicle("10", "BMW", 1, 260)
    )
}