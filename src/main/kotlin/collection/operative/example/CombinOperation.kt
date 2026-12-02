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