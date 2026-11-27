package collection.examplAll

fun main() {
    val numbers = (1..10).toList()
// chunk — split into fixed-size pages

    println(numbers.chunked(3))
}