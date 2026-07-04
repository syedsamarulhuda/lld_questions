package design_patterns.composite_pattern.view_hierarchy

fun main() {

    val root = LinearLayout(1)

    root.add(
        TextView(
            2,
            "Hello"
        )
    )

    root.add(
        Button(
            3,
            "Click me"
        )
    )

    val frameLayout =
        FrameLayout(4)

    frameLayout.add(
        ImageView(5)
    )

    frameLayout.add(
        TextView(
            6,
            "Nested"
        )
    )

    root.add(frameLayout)

    println("=== Measure ===")
    root.measure()

    println()

    println("=== Draw ===")
    root.draw()

    println()

    println(
        "Found: ${
            root.findById(6)
                ?.javaClass
                ?.simpleName
        }"
    )
}