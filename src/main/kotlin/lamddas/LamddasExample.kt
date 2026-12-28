package lamddas




fun main() {
    val validator: (String) -> Boolean = ::isValidEmail
    println(validator("a@b.com"))
    val add = { a: Int, b: Int -> a + b }
    println(add(1,2))

    val names = listOf("Ravi", "Anu", "Kiran")

    names.filter({ name: String -> name.length > 3 })  // 1. full form
    names.filter({ name -> name.length > 3 })          // 2. type is inferred
    names.filter() { name -> name.length > 3 }         // 3. last lambda moves outside ()
    names.filter { name -> name.length > 3 }           // 4. empty () removed
    names.filter { it.length > 3 }                     // 5. single parameter becomes "it"
    val onItemClick: (Int, String) -> Unit = { _, name -> println(name) }
    println(onItemClick(1,"Anand"))
    println(counter())  // 1
    println(counter())  // 2
}

fun createCounter(): () -> Int {
    var count = 0
    return { ++count }
}

val counter = createCounter()


fun isValidEmail(text:String) : Boolean = text.contains("@")