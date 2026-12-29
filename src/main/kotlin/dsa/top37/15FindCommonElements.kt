package dsa.top37


fun main() {
    val result = findCommonElements(arrayOf(1, 2, 3, 4), arrayOf(3, 4, 5, 6))
    println(result.joinToString())
}

fun findCommonElements(arr1: Array<Int>, arr2: Array<Int>): Array<Int> {
    //return arr1.intersect((arr2.toSet())).toTypedArray()
    val set = arr1.toHashSet()
    val result = mutableListOf<Int>()
    for(num in arr2) {
        if (num in set) {
            result.add(num)
        }
    }
    return result.toTypedArray()
}