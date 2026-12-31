package coroutine.practices.builders

import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking

fun main() = runBlocking {
    println("Coroutines ayns program started")
    val job = async {
        fetchApi("Api-1" ,1000)
    }
    val job1 = async {
        fetchApi("Api-2" ,1000)
    }
    val result1 = job.await()
    val result2 = job1.await()
    println("$result1 + $result2")

}

suspend fun fetchApi(apiName: String, time:Long) : String {
    println("fetch api name start $apiName")
    delay(time)
    println("fetch api name end $apiName")
    return "api fetch successfully for : $apiName"
}