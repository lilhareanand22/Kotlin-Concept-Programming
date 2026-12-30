package collection.operative.example

fun main() {
    var calls = 0
    val a = (1..1000).toList().map { calls++; it * 2 }.first { it > 10 }
    println("$a after $calls calls")

    calls = 0
    val b = (1..1000).asSequence().map { calls++; it * 2 }.first { it > 10 }
    println("$b after $calls calls")    // 12 after 6 calls
}