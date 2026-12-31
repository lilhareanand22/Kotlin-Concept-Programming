package coroutine.practices.structuralConcurrency

import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking


fun main() = runBlocking {
    val handler = CoroutineExceptionHandler { _, throwable -> println("Caught: ${throwable.message}")  }
    val scope = CoroutineScope(SupervisorJob() + handler)
    scope.launch { delay(100); error("A failed") }
    scope.launch { delay(300); println("B done")}
    delay(500)
    println("End")
}