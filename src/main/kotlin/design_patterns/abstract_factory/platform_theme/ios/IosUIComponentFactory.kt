package design_patterns.abstract_factory.platform_theme.ios

import design_patterns.abstract_factory.platform_theme.UIComponentFactory

class IosUIComponentFactory : UIComponentFactory {//This will be Actual in KMM
    override fun createButton() = IosButton()
    override fun createDialog() = IosDialog()
    override fun createTextField() = IosTextField()
}