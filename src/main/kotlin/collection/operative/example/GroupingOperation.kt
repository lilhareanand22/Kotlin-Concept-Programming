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

    groupByName(vehicles)
    groupByNameAndCount(vehicles)

    val staff = listOf(
        Employee3(1, "Asha", "Engineering", "Pune", 95_000),
        Employee3(2, "Ravi", "Engineering", "Delhi", 120_000),
        Employee3(3, "Meera", "Design", "Pune", 80_000),
        Employee3(4, "Sara", "Design", "Delhi", 85_000),
        Employee3(5, "Imran", "Sales", "Pune", 72_000)
    )
    val byDept = staff.groupBy { it.dept }
    println(byDept)
    println(byDept["Design"]?.map { it.name })
    println(staff.groupBy({ it.dept }, { it.name }))
    println(staff.groupingBy { it.city }.eachCount())
    println(staff.groupingBy { it.dept }.fold(0) { total, e -> total + e.salary })

    val result = staff
        .groupBy { it.city }
        .mapValues { (_, employees) ->
            employees.map { it.name }
        }

    println(result)

    val sentence = "to be or not to be"

    val result1 = sentence
        .split(" ")
        .groupingBy { it }
        .eachCount()

    println(result1)

}

fun groupByNameAndCount(vehicles: List<Vehicle>) {
    val result = vehicles.groupingBy{it.name}.eachCount()
    println(result)
}

fun groupByName(vehicles: List<Vehicle>) {
    val result = vehicles.groupBy{it.name}
    println(result)
}


data class Employee3(val id: Int, val name: String, val dept: String, val city: String, val salary: Int)
