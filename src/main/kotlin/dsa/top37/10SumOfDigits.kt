package dsa.top37



fun main() {
    val result = sumOfDigits(12345)
    println(result)
}

private fun sumOfDigits(num:Int) : Int {
    //return num.toString().map { it.toString().toInt() }.sum()
   var sum = 0
   var number = num
    while (number != 0) {
        sum += number%10
        number /=10
    }
    return sum
}