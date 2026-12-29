package dsa.top37


fun main() {
    val result = maxProduct(arrayOf(1, 3, 5, 7, 9))
    println(result)
}

fun maxProduct(arr:Array<Int>) : Int {
    require(arr.size >= 2) {"Array must contains at least 2 element"}
    var max1 = 0
    var max2 = 0
    for(num in arr) {
        if(num > max1) {
            max2 = max1
            max1 = num
        }else  if (num> max2){
            max2 = num
        }
    }
    return max1 * max2
}