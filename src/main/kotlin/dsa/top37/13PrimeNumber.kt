package dsa.top37


fun main() {
    val result = isPrime(7)
    println(result)
}

fun isPrime(n: Int) : Boolean {
    if (n <= 1) return false
    for (i in 2..Math.sqrt(n.toDouble()).toInt()) {
        if (n % i == 0) return false
    }
    return true

}
