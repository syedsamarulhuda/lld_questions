package design_patterns.abstract_factory.light_dark_theme

import design_patterns.abstract_factory.light_dark_theme.dark_mode.DarkThemeFactory
import design_patterns.abstract_factory.light_dark_theme.light_mode.LightThemeFactory

class ScreenRenderer {

    fun render(isDarkMode: Boolean) {
        val factory: UIComponentFactory = if (isDarkMode)
            DarkThemeFactory() else LightThemeFactory()
        Screen(factory)
    }
}