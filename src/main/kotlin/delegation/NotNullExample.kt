package delegation


import kotlin.properties.Delegates

class User1 {

    var name: String by Delegates.notNull()
}

fun main() {

    val user = User1()

    user.name = "Anand"

    println(user.name)
}