package flow

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.runBlocking

fun convertToEvenStringFlow(
    numbers: Flow<Int>
): Flow<String> {
    return numbers
        .filter { it%2 == 0}
        .map { it.toString()}
}

fun main() = runBlocking {
    convertToEvenStringFlow(flowOf(1, 2, 3, 4, 5, 6))
        .collect { number -> println(number) }
}
