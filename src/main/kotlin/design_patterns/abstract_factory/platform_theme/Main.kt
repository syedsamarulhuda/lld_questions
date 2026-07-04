package design_patterns.abstract_factory.platform_theme

fun main() {
    val factory = UIComponentFactoryProvider.get(Platform.IOS)
    Screen(factory)
}