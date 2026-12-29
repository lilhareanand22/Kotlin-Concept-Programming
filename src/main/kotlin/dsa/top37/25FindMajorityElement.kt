package dsa.top37


fun main() {
    val result = majorityElement(
        arrayOf(3, 3, 3,3,3,3,3,4, 2, 4, 4, 2, 4, 4)
    )

    println(result) // 4
}

fun majorityElement(arr:Array<Int>) : Int {
    var count = 0
    var candidate = 0
    for(num in arr) {
        if(count == 0) {
            candidate = num
        }
        if (candidate == num) {
            count++
        }else {
            count--
        }
    }
    return candidate
}