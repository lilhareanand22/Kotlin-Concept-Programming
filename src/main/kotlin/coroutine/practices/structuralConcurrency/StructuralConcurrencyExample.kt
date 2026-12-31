package coroutine.practices.structuralConcurrency

import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking


fun main() = runBlocking {
    coroutineScope {
         val parent = launch {
           launch { delay(1000); println("Child 1") }
           launch { delay(2000); println("Child 2") }
           println("Parent body done")
         }
        parent.join()
        println("All done")
     }
}