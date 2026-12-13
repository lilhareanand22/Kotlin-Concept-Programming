package delegation

import kotlin.properties.Delegates


class Employee {
    var age: Int by Delegates.vetoable(25) {
        property, oldValue, newValue ->

        println("Trying to change age: $oldValue -> $newValue")

        newValue >= 18
    }
}

fun main() {

    val employee = Employee()

    employee.age = 30

    println(employee.age)

    employee.age = 15

    println(employee.age)
}