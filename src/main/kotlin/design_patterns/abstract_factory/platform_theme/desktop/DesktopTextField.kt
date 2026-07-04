package design_patterns.abstract_factory.platform_theme.desktop

import design_patterns.abstract_factory.platform_theme.TextField

class DesktopTextField : TextField {
    override fun focus() = println("Desktop TextField")
}