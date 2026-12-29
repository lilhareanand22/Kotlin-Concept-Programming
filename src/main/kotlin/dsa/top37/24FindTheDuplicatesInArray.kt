package dsa.top37


fun main() {
    val result = findDuplicatesNumber(arrayOf(1, 2, 3, 4, 2, 5, 3))
    println(result.joinToString())
}

fun findDuplicatesNumber(arrayOf: Array<Int>) : Array<Int>{
    val seen = mutableSetOf<Int>()
    val duplicates = mutableListOf<Int>()
    for (num in arrayOf) {
        if (num in seen){
            duplicates.add(num)
        }else {
            seen.add(num)
        }
    }
    return duplicates.toTypedArray()
}
