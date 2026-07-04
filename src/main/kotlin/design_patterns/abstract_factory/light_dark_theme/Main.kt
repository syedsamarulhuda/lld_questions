package design_patterns.abstract_factory.light_dark_theme

import design_patterns.abstract_factory.light_dark_theme.theme_observer.ScreenThemeObserver
import design_patterns.abstract_factory.light_dark_theme.theme_observer.ThemeManager

fun main() {
    val themeManager = ThemeManager()
    val screenRenderer = ScreenRenderer()
    val screenThemeObserver = ScreenThemeObserver(screenRenderer)
    themeManager.register(screenThemeObserver)
    themeManager.changeTheme(true)
    themeManager.unregister(screenThemeObserver)
}