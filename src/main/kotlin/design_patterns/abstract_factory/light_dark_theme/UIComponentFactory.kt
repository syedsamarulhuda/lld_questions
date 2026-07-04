package design_patterns.abstract_factory.light_dark_theme

interface UIComponentFactory {
    fun createButton(): Button
    fun createDialog(): Dialog
    fun createTextField(): TextField
}