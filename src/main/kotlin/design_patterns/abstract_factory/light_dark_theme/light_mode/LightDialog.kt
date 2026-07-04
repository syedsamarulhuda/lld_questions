package design_patterns.abstract_factory.light_dark_theme.light_mode

import design_patterns.abstract_factory.light_dark_theme.Dialog

class LightDialog : Dialog {
    override fun show() = println("Show Light Dialog")
}