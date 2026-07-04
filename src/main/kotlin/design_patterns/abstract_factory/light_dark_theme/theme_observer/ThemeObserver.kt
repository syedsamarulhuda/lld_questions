package design_patterns.abstract_factory.light_dark_theme.theme_observer

interface ThemeObserver {
    fun onThemeChanged(isDarkMode: Boolean)
}