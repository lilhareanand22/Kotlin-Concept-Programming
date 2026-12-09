package coroutine.concurrency.propagation

import kotlinx.coroutines.*

//SupervisorJob is a special type of Job that allows child coroutines to fail independently.
fun main() =  runBlocking {
    val supervisor = SupervisorJob()
    val scope = CoroutineScope(
        coroutineContext + supervisor
    )

    scope.launch {
        try {
            println("Task 1 started")
            delay(500)
            throw RuntimeException("Task 1 failed")
        } catch(e: CancellationException) {
           println("Cancelllation excpetion")
        }catch(e:Exception) {
            println("Exception happen in task 1")
        }
    }

    scope.launch {
        println("Task 2 started ")
        delay(1000)
        println("Task 2 completed")
    }

    delay(1500)
    println("Supervisor active: ${supervisor.isActive}")
    supervisor.cancel()
}