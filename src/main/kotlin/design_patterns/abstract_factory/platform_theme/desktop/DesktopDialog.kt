package design_patterns.abstract_factory.platform_theme.desktop

import design_patterns.abstract_factory.platform_theme.Dialog

class DesktopDialog : Dialog {
    override fun show() = println("Desktop Dialog")
}