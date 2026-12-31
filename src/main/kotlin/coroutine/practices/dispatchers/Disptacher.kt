package coroutine.practices.dispatchers

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext


fun main() = runBlocking{
    println("thread startwith:${Thread.currentThread().name}")
   launch(Dispatchers.Default) {
       println("This is default thread:${Thread.currentThread().name}")
       // Simulate heavy calculation
       val sum = (1..1_000_000).sum()
      println("Summary : $sum")
   }.join()

    withContext(Dispatchers.IO){
        println("This is IO thread:${Thread.currentThread().name}")
    }

}