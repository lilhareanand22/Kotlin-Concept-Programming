package coroutine.practices.coperativeCancellation

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking


fun main() = runBlocking{
val job = launch(Dispatchers.Default) {
    for(id in 1..10) {
        ensureActive()
        processPhoto(id)
    }
}
    delay(500)
    println("User tapped Cancel")
    job.cancelAndJoin()
    println("Stopped")
}

fun processPhoto(id:Int) {
    val end = System.currentTimeMillis() + 200
    while (System.currentTimeMillis() < end) {
        println("Processed photo $id")
    }
 }