package inlinefunction



//inline fun processData(
//    action: () -> Unit,
//    noinline callback: () -> Unit ) {
//    action()
//    callback()
//}

inline fun processData(
    action: () -> Unit,
    noinline callback: () -> Unit
) {
    action()
    callback()
}

