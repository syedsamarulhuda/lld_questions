package design_patterns.abstract_factory.platform_theme

interface UIComponentFactory { //In KMM this will expect
    fun createButton(): Button
    fun createDialog(): Dialog
    fun createTextField(): TextField
}