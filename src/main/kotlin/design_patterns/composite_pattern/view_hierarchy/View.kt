package design_patterns.composite_pattern.view_hierarchy

abstract class View(
    id: Int
) : ViewComponent(id) {

    override fun findById(
        id: Int
    ): ViewComponent? {
        return if (this.id == id) this else null
    }
}