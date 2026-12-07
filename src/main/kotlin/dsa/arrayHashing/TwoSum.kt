package dsa.arrayHashing



fun main() {
    val nums = intArrayOf(2, 7, 11, 8,15)
    val target = 19

    //val result = twoSumBruteForce(nums, target)
    val result = twoSumOptimized(nums, target)
    println(result.contentToString())
}

fun twoSumBruteForce(nums:IntArray, target:Int) : IntArray{
    for(i in nums.indices){
        for(j in i+1 until nums.size) {
            if(nums[i] + nums[j] == target) {
               return intArrayOf(i,j)
            }
        }
    }

    return intArrayOf()
}

fun twoSumOptimized(nums: IntArray, target: Int): IntArray {
    val map = HashMap<Int, Int>()

    for(i in nums.indices){
        val current = nums[i]
        val needed = target - current
        if(map.containsKey(needed)){
            return intArrayOf(map[needed]!!, i)
        }
        map[current] = i
    }
    return intArrayOf()
}

