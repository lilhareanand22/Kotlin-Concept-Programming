package coroutine.practices.builders

import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main() = runBlocking {
   println("Coroutines program started")
    val job = launch {
        println("Coroutines launch started")
        delay(1000)
        println("Coroutines launch End")
    }
    job.join()
    println("Coroutines program End")
}