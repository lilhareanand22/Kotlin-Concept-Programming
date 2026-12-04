package flow.operative.combinoperation



data class Vehicle(
    val id: String,
    val name: String,
    val age: Int,
    val topSpeed: Int
)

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