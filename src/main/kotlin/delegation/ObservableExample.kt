package delegation

import kotlin.properties.Delegates


class User {
    var name: String by Delegates.observable("Guest") {
        property, oldValue, newValue ->
        println("Property: ${property.name}")
        println("Old value: $oldValue")
        println("New value: $newValue")

    }
}

fun main() {

    val user = User()

    user.name = "Anand"

    user.name = "Rahul"
}