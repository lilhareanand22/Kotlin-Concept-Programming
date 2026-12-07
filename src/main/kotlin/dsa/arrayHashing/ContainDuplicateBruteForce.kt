package dsa.arrayHashing

fun main() {
    val nums = intArrayOf(1, 2, 3, 1)

    println(containsDuplicate(nums))
}

fun containsDuplicateBruteForce(nums:IntArray) : Boolean {
    for(i in nums.indices) {
        for(j in i + 1 until nums.size) {
            if(nums[i] == nums[j]) {
                return true
            }
        }
    }


    return false
}
fun containsDuplicate(nums: IntArray): Boolean {
    val set = HashSet<Int>()
    for(num in nums) {
        if(set.contains(num)) {
            return true
        }
        set.add(num)
    }
  return false
}