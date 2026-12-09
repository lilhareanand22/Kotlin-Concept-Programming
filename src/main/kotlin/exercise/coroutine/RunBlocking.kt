package exercise.coroutine

import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking


fun main() = runBlocking {
   println("program start on thread: ${Thread.currentThread().name}")
    runBlocking {
        println("Inside runBlocking on thread: ${Thread.currentThread().name}")
        delay(1000L) // Non-blocking delay
        println("Task inside runBlocking completed.")
    }
    println("Program ends.")
}