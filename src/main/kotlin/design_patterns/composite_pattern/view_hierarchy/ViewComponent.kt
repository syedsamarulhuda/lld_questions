package design_patterns.composite_pattern.view_hierarchy

abstract class ViewComponent(
    val id: Int
) {
    abstract fun measure()

    abstract fun draw()

    abstract fun findById(
        id: Int
    ): ViewComponent?
}