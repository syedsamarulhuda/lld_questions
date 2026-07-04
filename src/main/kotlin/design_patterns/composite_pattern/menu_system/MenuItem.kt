package design_patterns.composite_pattern.menu_system

class MenuItem(title: String) : MenuComponents(title) {
    override fun render(indent: String) {
        val status = if (isEnabled) "📄" else "🚫"
        println("$indent$status $title")
    }

    override fun findByTitle(title: String): MenuComponents? {
        return if (this.title == title) this else null
    }
}