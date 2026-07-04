package design_patterns.composite_pattern.view_hierarchy

class ImageView(
    id: Int
) : View(id) {

    override fun measure() {
        println("Measure ImageView($id)")
    }

    override fun draw() {
        println("Draw ImageView($id)")
    }
}