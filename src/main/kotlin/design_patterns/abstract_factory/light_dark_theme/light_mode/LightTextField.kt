package design_patterns.abstract_factory.light_dark_theme.light_mode

import design_patterns.abstract_factory.light_dark_theme.TextField

class LightTextField : TextField {
    override fun focus() = println("Focus Light TextField")
}