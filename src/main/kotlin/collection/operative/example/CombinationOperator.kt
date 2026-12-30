package collection.operative.example

fun main() {
    val names = listOf("Asha", "Ravi", "Meera")
    val marks = listOf(90, 85)
    println(names zip marks)
    println(names.zip(marks) { n, m -> "$n: $m" })
    val (letters, numbers) = listOf("a" to 1, "b" to 2).unzip()
    println(letters)                                  // [a, b]
    println(numbers)                                  // [1, 2]
    val yesterday = setOf("chat", "maps", "music")
    val today = setOf("chat", "music", "camera", "notes")
    val addedApps = today - yesterday
    val removedApps = yesterday - today

    println("Added apps: $addedApps")
    println("Removed apps: $removedApps")

    println(listOf(1, 2, 2, 3) - 2)
    println(listOf(1, 2, 2, 3) - listOf(2))

}