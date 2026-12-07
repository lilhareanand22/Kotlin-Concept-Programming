package dsa.arrayHashing

fun main() {

    val nums = intArrayOf(100, 4, 200, 1, 3, 2)

    println(longestConsecutive(nums))
}

fun longestConsecutiveBruteForce(nums: IntArray) : Int{
    var longest = 0
    for(num in nums) {
        var current = num
        var count = 1
        while(nums.contains(current + 1)) {
            count++
            current++
        }
        longest = maxOf(longest, count)
    }
    return longest
}

fun longestConsecutive(nums: IntArray): Int {
    var longest = 0
    val numSet = nums.toHashSet()
    for(num in numSet) {
        if(!numSet.contains(num - 1)) {
           var current = num
            var count = 1
            while(numSet.contains(current + 1)){
                count++
                current++
            }
           longest = maxOf(longest, count)

        }
    }
    return longest
}
