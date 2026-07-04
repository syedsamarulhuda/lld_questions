package design_patterns.composite_pattern.menu_system

class Menu(title: String) : MenuComponents(title) {
    private val children = mutableListOf<MenuComponents>()

    fun add(child: MenuComponents) = children.add(child)
    fun remove(child: MenuComponents) = children.remove(child)

    override fun render(indent: String) {
        val status = if (isEnabled) "📋" else "🚫"
        println("$indent$status $title")
        children.forEach { it.render("$indent  ") }
    }

    override fun findByTitle(title: String): MenuComponents? {
        if (this.title == title) return this
        children.forEach { child ->
            val result = child.findByTitle(title)
            if (result != null) return result
        }
        return null
    }

    override fun enable() {
        isEnabled = true
        children.forEach { it.enable() } // ← it.enable() not enable()
    }

    override fun disable() {
        isEnabled = false
        children.forEach { it.disable() } // ← it.disable() not disable()
    }
}