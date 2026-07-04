package design_patterns.abstract_factory.light_dark_theme.theme_observer

import design_patterns.abstract_factory.light_dark_theme.ScreenRenderer

class ScreenThemeObserver(private val renderer: ScreenRenderer) : ThemeObserver {

    override fun onThemeChanged(isDarkMode: Boolean) {
        val mode = if (isDarkMode) "Dark Mode" else "Light Mode"
        println("On Theme Change:-> $mode")
        renderer.render(isDarkMode)

    }
}