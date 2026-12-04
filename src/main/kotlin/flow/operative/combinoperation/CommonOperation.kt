package flow.operative.combinoperation

import kotlinx.coroutines.flow.asFlow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.runBlocking

fun main() = runBlocking {
     example()

}

//Get names of vehicles whose top speed is greater than 180.
suspend fun example() {
    getVehicles()
        .asFlow()
        .filter{it.topSpeed>180}
        .map{it.name}
        .collect{ name ->
            println("Vehicle Name: $name")
        }
}
