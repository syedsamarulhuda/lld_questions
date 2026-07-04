package design_patterns.abstract_factory.platform_theme.desktop

import design_patterns.abstract_factory.platform_theme.UIComponentFactory

class DesktopUIComponentFactory : UIComponentFactory {
    override fun createButton() = DesktopButton()
    override fun createDialog() = DesktopDialog()
    override fun createTextField() = DesktopTextField()
}
