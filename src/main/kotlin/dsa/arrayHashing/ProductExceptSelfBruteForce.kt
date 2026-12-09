package dsa.arrayHashing




fun main() {
    val nums = intArrayOf(1, 2, 4, 6)

    val result = productExceptSelf(nums)

    println(result.contentToString())
}

fun productExceptSelfBruteForce(nums:IntArray) : IntArray {
    val result = IntArray(nums.size)
    for (i in nums.indices) {
        var product = 1
        for(j in nums.indices) {
            if(i != j) {
                product *= nums[j]
            }

        }
        result[i] = product
    }


    return result
}

fun productExceptSelf(nums: IntArray): IntArray {
    val result = IntArray(nums.size)
    var prefix = 1
    for(i in nums.indices) {
        result[i] = prefix
        prefix *= nums[i]
    }
    var suffix = 1
    for(i in nums.lastIndex downTo 0) {
        result[i] *= suffix
        suffix *= nums[i]
    }
   return  result
}