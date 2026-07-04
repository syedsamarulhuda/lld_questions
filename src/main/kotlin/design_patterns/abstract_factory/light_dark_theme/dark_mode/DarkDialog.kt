package design_patterns.abstract_factory.light_dark_theme.dark_mode

import design_patterns.abstract_factory.light_dark_theme.Dialog

class DarkDialog : Dialog {
    override fun show() = println("Show Dark Dialog")
}