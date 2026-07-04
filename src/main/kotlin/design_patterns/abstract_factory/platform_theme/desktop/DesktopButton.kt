package design_patterns.abstract_factory.platform_theme.desktop

import design_patterns.abstract_factory.platform_theme.Button

class DesktopButton : Button {
    override fun render() = println("Desktop Button")
}