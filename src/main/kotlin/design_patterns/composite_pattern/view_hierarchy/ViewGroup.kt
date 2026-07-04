package design_patterns.composite_pattern.view_hierarchy

abstract class ViewGroup(
    id: Int
) : ViewComponent(id) {

    protected val children =
        mutableListOf<ViewComponent>()

    fun add(
        child: ViewComponent
    ) {
        children.add(child)
    }

    override fun measure() {
        println("${javaClass.simpleName}($id) measure")

        children.forEach {
            it.measure()
        }
    }

    override fun draw() {
        println("${javaClass.simpleName}($id) draw")

        children.forEach {
            it.draw()
        }
    }

    override fun findById(
        id: Int
    ): ViewComponent? {

        if (this.id == id) {
            return this
        }

        children.forEach { child ->
            val result = child.findById(id)

            if (result != null) {
                return result
            }
        }

        return null
    }
}