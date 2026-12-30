package collection.operative.example


fun main() {
    val nums = listOf(5, 3, 8, 1, 8, 2)
    println(nums.take(2))              // [5, 3]        first 2
    println(nums.takeLast(2))          // [8, 2]        last 2
    println(nums.drop(2))              // [8, 1, 8, 2]  skip first 2
    println(nums.dropLast(2))          // [5, 3, 8, 1]  skip last 2
    println(nums.takeWhile { it != 1 })  // [5, 3, 8]   until the condition fails
    println(nums.dropWhile { it != 1 })  // [1, 8, 2]   from where it fails
    println(nums.slice(1..3)) // [3, 8, 1]     by positions

   //Split into groups
    println(nums.chunked(4))
    println(nums.windowed(3))
    println(nums.zipWithNext { a, b -> b - a })

}