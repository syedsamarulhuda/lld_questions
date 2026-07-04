package design_patterns.abstract_factory.light_dark_theme.light_mode

import design_patterns.abstract_factory.light_dark_theme.UIComponentFactory

class LightThemeFactory : UIComponentFactory {
    override fun createButton() = LightButton()
    override fun createDialog() = LightDialog()
    override fun createTextField() = LightTextField()
}