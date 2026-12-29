package dsa.top37


fun main() {
    val result = findMissingNumber(arrayOf(1, 2, 4, 5), 5)
    println(result)
}

fun findMissingNumber(arr: Array<Int>, n:Int) : Int {
    val totalSum = (n *(n+1))/ 2
    val arrSum = arr.sum()
    return totalSum - arrSum
}