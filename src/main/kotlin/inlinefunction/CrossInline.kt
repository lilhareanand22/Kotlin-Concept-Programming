package inlinefunction



inline fun execute(
    crossinline action: () -> Unit
) {
    val runnable = Runnable {
        action()
    }

    runnable.run()
}