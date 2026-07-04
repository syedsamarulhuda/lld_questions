package design_patterns.composite_pattern.view_hierarchy

class TextView(
    id: Int,
    private val text: String
) : View(id) {

    override fun measure() {
        println("Measure TextView($id): $text")
    }

    override fun draw() {
        println("Draw TextView($id): $text")
    }
}