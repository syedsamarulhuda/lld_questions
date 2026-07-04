package design_patterns.abstract_factory.light_dark_theme.dark_mode

import design_patterns.abstract_factory.light_dark_theme.TextField

class DarkTextField : TextField {
    override fun focus() = println("Focus Dark TextField")
}