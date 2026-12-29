package dsa.top37


fun main() {
    val result = sortByLength(listOf("apple", "banana", "cherry", "kiwi"))
    println(result.joinToString())
}

fun sortByLength(listOf: List<String>) : List<String> {
   return listOf.sortedBy { it.length }
}

