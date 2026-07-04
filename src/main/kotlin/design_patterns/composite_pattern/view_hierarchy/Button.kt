package design_patterns.composite_pattern.view_hierarchy

class Button(
    id: Int,
    private val text: String
) : View(id) {

    override fun measure() {
        println("Measure Button($id): $text")
    }

    override fun draw() {
        println("Draw Button($id): $text")
    }
}