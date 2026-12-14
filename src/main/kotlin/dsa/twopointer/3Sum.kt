package dsa.twopointer


fun main() {

    val nums = intArrayOf(-1, 0, 1, 2, -1, -4)

    val result = threeSumBruteForce(nums)

    println(result)
}

fun threeSumBruteForce(nums:IntArray): List<List<Int>>{
    val result = mutableListOf<List<Int>>()
    for(i in nums.indices){
        for(j in i + 1 until nums.size) {
            for(k in j + 1 until  nums.size) {
                if(nums[i] + nums[j] + nums[k] == 0) {
                    val triple = listOf(
                        nums[i],
                        nums[j],
                        nums[k]
                    ).sorted()
                    if(triple !in result) {
                        result.add(triple)
                    }
                }
            }
        }
    }


    return result
}

fun threeSum(nums: IntArray): List<List<Int>> {
    val result = mutableListOf<List<Int>>()
    nums.sort()
    for(i in 0 until nums.size - 2) {
        if(i > 0 && nums[i] == nums[i - 1]){
            continue
        }
        var left = i + 1
        var right = nums.size - 1
        while(left < right) {
           val sum = nums[i] + nums[left] + nums[right]
            when {
                sum<0 -> {
                    left++
                }
                sum>0 -> {
                    right --
                }
                else -> {
                    result.add(
                       listOf(nums[i],
                        nums[left],
                        nums[right]
                       )
                    )
                  left ++
                  right --
                  while(left<right && nums[left] == nums[left - 1]) {
                      left++
                  }
                    while(left<right && nums[right] == nums[right + 1]) {
                        right --
                    }
                }
            }

        }

    }
    return result

}