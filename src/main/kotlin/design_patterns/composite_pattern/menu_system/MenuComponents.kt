package design_patterns.composite_pattern.menu_system

abstract class MenuComponents(val title: String) {
    var isEnabled = true
    abstract fun render(indent: String = "")
    abstract fun findByTitle(title: String): MenuComponents?

    open fun enable() { isEnabled = true }
    open fun disable() { isEnabled = false }
}