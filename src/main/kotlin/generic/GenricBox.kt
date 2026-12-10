package generic

class Box<T>(private val value: T) {
    fun add(value: T) {

    }
    fun getValue(): T {
        return value
    }
}

fun main() {
    val stringBox = Box<String>("Kotlin")

    val intBox = Box<Int>(100)

    val booleanBox = Box<Boolean>(true)

    println(stringBox.getValue())
    println(intBox.getValue())
    println(booleanBox.getValue())
}