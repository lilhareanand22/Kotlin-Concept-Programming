package inlinefunction


inline fun executeOperation(operation:() -> Unit) {
    operation()
}


fun main() {
    executeOperation{
        println("Hello")
    }
}