package dsa.top37

fun main() {
    val result = findMax(arrayOf(1, 3, 5, 7, 2))
    println(result)
}

fun findMax(arrayOf: Array<Int>) : Int {
    //return arrayOf.maxOrNull()
    var max = arrayOf[0]
    for (num in 1 until arrayOf.size) {
        if(arrayOf[num] > max) {
            max = arrayOf[num]
        }
    }
    return max
}

