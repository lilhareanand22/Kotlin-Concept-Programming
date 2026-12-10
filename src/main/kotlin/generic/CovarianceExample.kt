package generic

// produces
//Meaning: If Dog is a subtype of Animal, then Box<Dog> can be treated as Box<Animal>.
//In simple language:
//A generic class marked with out can produce or return values of type T.



open class Animal1 {
    fun eat() {
        println("Animal is eating")
    }


}

class Dog1 : Animal1() {
    fun bark() {
        println("Dog is barking")
    }
}

class Box2<out T>(private val value: T) {

    fun getValue(): T {
        return value
    }

}

fun main() {

    val dogBox: Box2<Dog1> = Box2(Dog1())
    dogBox.getValue().bark()

    // Allowed because of covariance
    val animalBox: Box2<Animal1> = dogBox

    animalBox.getValue().eat()


}