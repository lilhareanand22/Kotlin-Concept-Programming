package coroutine.practices.structuralConcurrency

import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.runBlocking

fun main() = runBlocking{

    coroutineScope {
        val user = async {
            println("Fetch user gets")
            1
        }
        var order = async {
            println("Fetch Order gets")
            2
        }
       val result = user.await()
       val result1 = order.await()
       println("$result  +  $result1")
    }
}