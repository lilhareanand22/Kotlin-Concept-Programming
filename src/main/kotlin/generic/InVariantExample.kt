package generic

// Invariance : Default behaviour in Kotlin Generics
// Meaning: A generic type must match exactly. Parent-child relationships are not automatically accepted.

open class Animal

class Dog : Animal()

class Box1<T>(val value: T)

fun main() {

    val dogBox: Box1<Dog> = Box1(Dog())

    //Compilation error
    //val animalBox: Box<Animal> = dogBox

}