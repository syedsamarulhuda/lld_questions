package design_patterns.abstract_factory.light_dark_theme.dark_mode

import design_patterns.abstract_factory.light_dark_theme.UIComponentFactory

class DarkThemeFactory : UIComponentFactory {
    override fun createButton() = DarkButton()
    override fun createDialog() = DarkDialog()
    override fun createTextField() = DarkTextField()
}