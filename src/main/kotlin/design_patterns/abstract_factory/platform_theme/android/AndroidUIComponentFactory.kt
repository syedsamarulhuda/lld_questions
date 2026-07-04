package design_patterns.abstract_factory.platform_theme.android

import design_patterns.abstract_factory.platform_theme.UIComponentFactory

class AndroidUIComponentFactory : UIComponentFactory {//This will be Actual in KMM
    override fun createButton() = AndroidButton()
    override fun createDialog() = AndroidDialog()
    override fun createTextField() = AndroidTextField()
}