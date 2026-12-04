package flow.operative.combinoperation

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.asFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.fold
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.merge
import kotlinx.coroutines.flow.reduce
import kotlinx.coroutines.flow.retry
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.flow.zip
import kotlinx.coroutines.runBlocking

fun main() = runBlocking {
     example1()
     example2()
     example3()
     example4()
     example5()
     example6()
     example7()
     example8()
     example9()
     example10()
     example11()
     example12()
     example13()
     example14()
     example15()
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

//Calculate the average top speed of all vehicles.
suspend fun example6() {
    val result = getVehicles()
        .asFlow()
        .map { it.topSpeed }
        .fold(0 to 0) { acc, speed ->
            (acc.first + speed) to (acc.second + 1)
        }

    val average = result.first.toDouble() / result.second

    println("6. Average speed: $average")
}

//Find the count of vehicles for each brand.
suspend fun example7() {
    val result = getVehicles()
        .asFlow()
        .toList()
        .groupingBy { it.name }
        .eachCount()

    println("7. Find the count of vehicles for each brand :$result")
}

//Combine vehicle brand and maximum speed streams to produce a display message.
suspend fun example8() {
    println("8.Combine vehicle brand and maximum speed streams to produce a display message.")
    val brandFlow = flowOf("BMW", "Audi", "Tesla")
    val speedFlow = flowOf(220, 200, 250, 270)

    brandFlow
        .combine(speedFlow) { brand, speed ->
            "$brand : $speed km/h"
        }
        .collect {
            println(it)
        }
}

//Search vehicles dynamically by brand name.
suspend fun example9() {
    val vehiclesFlow = flowOf(getVehicles())
    val searchFlow = flowOf("BMW")

    vehiclesFlow
        .combine(searchFlow) { vehicles, query ->
            vehicles.filter {
                it.name.contains(query, ignoreCase = true)
            }
        }
        .collect { result ->
            println("9.Search vehicles dynamically by brand name: $result")
        }
}

//Pair vehicle names with their corresponding speed values.
suspend fun example10() {
    println("10.Pair vehicle names with their corresponding speed values.")
    val names = flowOf("BMW", "Audi", "Tesla")
    val speeds = flowOf(220, 200, 250)

    names
        .zip(speeds) { name, speed ->
            "$name : $speed"
        }
        .collect {
            println(it)
        }
}

//Receive vehicles from two independent streams in one collector.
suspend fun example11() {
    println("11.Receive vehicles from two independent streams in one collector")
    val fastVehicles = flowOf("BMW", "Tesla")
    val premiumVehicles = flowOf("Audi", "Mercedes")

    merge(fastVehicles, premiumVehicles)
        .collect {
            println(it)
        }
}

//When a new search query arrives, cancel the previous search and process the latest query.
@OptIn(ExperimentalCoroutinesApi::class)
suspend fun example12() {
    val searchFlow = flow {
        emit("B")
        emit("BM")
        emit("BMW")
    }

    searchFlow
        .flatMapLatest { query ->
            flow {
                delay(100)
                emit(
                    getVehicles().filter {
                        it.name.contains(query, true)
                    }
                )
            }
        }
        .collect {
            println("12: Search latest query using flatMapLatest: $it")
        }
}

suspend fun example13() {
    println("13: Filter nullable vehicle values")
    val vehicleFlow: Flow<Vehicle?> = flowOf(
        getVehicles()[0],
        null,
        getVehicles()[1],
        null
    )

    vehicleFlow
        .filterNotNull()
        .map { it.name }
        .collect {
            println(it)
        }
}

//Handle errors while processing a vehicle stream.
suspend fun example14() {
    println("14:Handle exceptions using catch")
    flow {
        emit("BMW")
        emit("Audi")
        throw RuntimeException("Vehicle API failed")
    }
        .map { it.uppercase() }
        .catch { error ->
            println("Error: ${error.message}")
        }
        .collect {
            println(it)
        }
}

//Retry a failed request up to three times.

suspend fun example15() {
    println("15: Retry a failed request up to three times")
    var attempts = 0

    flow {
        attempts++
        println("Attempt: $attempts")

        if (attempts < 3) {
            throw RuntimeException("API failed")
        }

        emit("Vehicle data loaded")
    }
        .retry(2)
        .catch {
            println("Failed: ${it.message}")
        }
        .collect {
            println(it)
        }
}

