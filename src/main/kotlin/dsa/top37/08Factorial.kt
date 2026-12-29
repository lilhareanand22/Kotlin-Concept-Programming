package dsa.top37





fun main() {
    val result = factorial(5)
    println(result)
}

fun factorial(n: Int): Int {
    return if(n<= 1) 1 else n * factorial(n -1 )
}