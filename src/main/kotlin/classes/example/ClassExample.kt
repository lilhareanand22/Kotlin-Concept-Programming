package classes.example

open class Animal {

    open fun sound() {
        println("classes.example.Animal")
    }
}

class Dog : Animal() {

    override fun sound() {
        println("classes.example.Dog")
    }
}


fun main() {
    val animal: Animal = Animal()

    animal.sound()
}