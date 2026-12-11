package dsa.arrayHashing



fun main() {
    val arr = intArrayOf(40,10,20,30)
    print("Rank of array is: ${arrayRankTransform(arr).contentToString()}")

}

fun arrayRankTransform(arr: IntArray) : IntArray {
    if(arr.isEmpty()) return intArrayOf()
    var sort = arr.clone()
    sort.sort()
    val map = HashMap<Int, Int>()
    var rank = 1
    for(i in sort) {
        if(!map.containsKey(i))
            map[i] = rank
            rank++
    }
    var result = IntArray(arr.size)
    for(i in arr.indices) {
        result[i] = map[arr[i]]!!
    }
    return result
}
