package dsa.top37


fun main() {
    val result = secondLargest(arrayOf(1, 3, 4, 2, 5))
    println(result)
}

fun secondLargest(nums:Array<Int>): Int? {
//    val sortedArray = nums.sorted()
//    if(sortedArray.size > 1) {
//        return sortedArray[sortedArray.size-2]
//    } else {
//        return null
//    }
    if(nums.size< 2) {
        return null
    }
    var largest = 0
    var secondLargest = 0
    for(value in nums) {
        if(largest == null || value>=largest) {
            secondLargest = largest
            largest = value

        }else if (secondLargest == null || value > secondLargest) {
            secondLargest = value
        }

    }
    return secondLargest
}