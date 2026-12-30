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
    println(staff.filter { it.salary > 80_000 }.map { it.name })

    println(staff.filterNot { it.city == "Pune" }.map { it.name })
    println(listOf(1, null, 2).filterNotNull())                     // [1, 2]
    println(listOf(1, "two", 3.0).filterIsInstance<String>())

    val prices = mapOf("tea" to 10, "coffee" to 25)
    println(prices.filterValues { it > 15 })

    val (high, others) = staff.partition { it.salary >= 85_000 }
    println(high.map { it.name })     // [Asha, Ravi]
    println(others.map { it.name })   // [Meera, Imran]
    println(staff.any { it.city == "Delhi" })     // true: at least one
    println(staff.all { it.salary > 50_000 })     // true: every one
    println(staff.none { it.salary > 200_000 })   // true: not a single one
    println(staff.count { it.city == "Pune" })    // 2
    println("SQL" in staff[0].skills)

    println(staff.filter { it.city == "Pune" && "SQL" in it.skills}.map { it.name })
    println("-------------")
    println(staff.filter { it.skills.isEmpty()}.map { it.name })

    println("-------------")
    println(staff.filter { it.city == "Delhi" && it.salary > 100000}.map { it.name })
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



val staff = listOf(
    Employee1("Asha", "Pune", 95_000, listOf("Kotlin", "SQL")),
    Employee1("Ravi", "Delhi", 120_000, listOf("Kotlin", "AWS")),
    Employee1("Meera", "Pune", 80_000, listOf("Figma")),
    Employee1("Imran", "Delhi", 72_000, emptyList())
)
data class Employee1(val name: String, val city: String, val salary: Int, val skills: List<String>)
