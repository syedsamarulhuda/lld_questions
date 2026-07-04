package kotlin_prep.inline

fun measure(
    block: () -> Unit
) {
    println("Start")
    block()
    println("End")
}