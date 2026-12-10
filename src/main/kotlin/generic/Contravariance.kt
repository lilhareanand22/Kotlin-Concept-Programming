package generic

// Consumer
//Meaning: A generic type reverses the subtype relationship



open class Animal3

class Dog3 : Animal3()

class AnimalProcessor<in T> {

    fun process(value: T) {
        println("Processing: $value")
    }
}

fun main() {

    val animalProcessor: AnimalProcessor<Animal3> =
        AnimalProcessor()

    val dogProcessor: AnimalProcessor<Dog3> =
        animalProcessor

    dogProcessor.process(Dog3())
}

//Concept	Keyword	Assignment
//Invariance	None	Exact type only
//Covariance	out	Child → Parent
//Contravariance	in	Parent → Child

//Declaration	Allowed?
//Box<Dog> → Box<Animal> (invariant)	No
//Box<Dog> → Box<Animal> (out)	Yes
//Consumer<Animal> → Consumer<Dog> (in)	Yes