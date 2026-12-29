package dsa.top37

fun main() {
    val result = removeDuplicates(listOf(1, 2, 2, 3, 4, 4, 5))
    println(result)  // Output: [1, 2, 3, 4, 5]
}

fun removeDuplicates(nums: List<Int>) : List<Int> {
    //return nums.distinct()
    val set = HashSet<Int>()
    var arrayList = ArrayList<Int>()
    for(num in nums) {
        if(set.add(num)) {
            arrayList.add(num)
        }
    }
    return arrayList
}