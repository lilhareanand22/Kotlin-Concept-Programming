package dsa.top37


fun main() {
    val result = generateFibonacci(10)
    println(result)
}

fun generateFibonacci(num : Int) : List<Int> {
    val fibonacci = mutableListOf(0,1)
    for(i in 2 until num) {
        fibonacci.add(fibonacci[i-1] + fibonacci[i-2])
    }
    return fibonacci
}