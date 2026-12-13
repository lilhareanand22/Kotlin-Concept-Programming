package delegation



class User2(private val userData: Map<String, Any>) {

    val name: String by userData

    val age: Int by userData

    val city: String by userData
}

fun main() {

    val data = mapOf(
        "name" to "Anand",
        "age" to 30,
        "city" to "Pune"
    )

    val user = User2(data)

    println(user.name)
    println(user.age)
    println(user.city)
}