package design_patterns.abstract_factory.platform_theme

import design_patterns.abstract_factory.platform_theme.android.AndroidUIComponentFactory
import design_patterns.abstract_factory.platform_theme.desktop.DesktopUIComponentFactory
import design_patterns.abstract_factory.platform_theme.ios.IosUIComponentFactory

object UIComponentFactoryProvider {
    fun get(platform: Platform): UIComponentFactory = when(platform) {
        Platform.ANDROID -> AndroidUIComponentFactory()
        Platform.IOS -> IosUIComponentFactory()
        Platform.DESKTOP -> DesktopUIComponentFactory()
    }
}