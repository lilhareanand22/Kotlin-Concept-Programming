package generic


interface List<out E>

open class Animal5
class Dog5 : Animal5()

fun main() {

  //  val dogs: List<Dog5> = listOf(Dog5())

  //  val animals: List<Animal5> = dogs

   // println(animals.size)

   // val dogsA: MutableList<Dog5> = mutableListOf(Dog5())

// Compilation error
//val animals: MutableList<Animal5> = dogsA

    val animalConsumer: (Animal5) -> Unit = {
        println("Processing animal")
    }

    val dogConsumer: (Dog5) -> Unit = animalConsumer
}