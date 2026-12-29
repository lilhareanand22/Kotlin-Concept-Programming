package dsa.top37

import kotlin.contracts.ReturnsNotNull


fun main() {
    val result = findSingleElement(arrayOf(4, 1, 2, 1, 2))
    println(result)
}

fun findSingleElement(arrayOf: Array<Int>) : Int {
   val map = HashMap<Int, Int>()
    for (num in arrayOf) {
        map[num] = map.getOrDefault(num, 0) + 1
    }
    for (num in arrayOf) {
        if (map[num] == 1) return num
    }
    throw IllegalArgumentException("Array does not contain a single element")
}

