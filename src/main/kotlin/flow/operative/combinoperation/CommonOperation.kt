package flow.operative.combinoperation

import kotlinx.coroutines.flow.asFlow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.reduce
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.runBlocking

fun main() = runBlocking {
     example1()
     example2()
     example3()
     example4()
     example5()
}

//Get names of vehicles whose top speed is greater than 180.
suspend fun example1() {
    getVehicles()
        .asFlow()
        .filter{it.topSpeed>180}
        .map{it.name}
        .collect{ name ->
            println("Vehicle Name: $name")
        }
}

//Get unique names of vehicles whose speed is greater than 180 and age is less than 5
suspend fun example2(){
    val result = getVehicles()
        .asFlow()
        .filter { it.topSpeed > 180 && it.age < 5 }
        .map { it.name }
        .toList()
        .distinct()

    println("2.Get unique name of vehicles whose speed id granter than 180 and age is less than 5: $result")
}

// Convert each vehicle into a readable message.
suspend fun example3() {
    println("3.Convert each vehicle into a readable message:")
    getVehicles()
        .asFlow()
        .map {
            "${it.name} has top speed ${it.topSpeed}"
        }
        .collect {
            println(it)
        }
}

//Find the vehicle with the highest top speed.
suspend fun example4() {
   val result = getVehicles()
        .asFlow()
        .reduce{current, fasted ->
            if(current.topSpeed > fasted.topSpeed) {
               current
            } else  {
               fasted
            }
        }
    println("4.Find the vehicle with the highest top speed: $result")
}

suspend fun example5() {
    val result = getVehicles()
        .asFlow()
        .map{it.topSpeed}
        .reduce{ total , speed ->
            total+speed
        }
    println("5:Total speed: $result")
}

