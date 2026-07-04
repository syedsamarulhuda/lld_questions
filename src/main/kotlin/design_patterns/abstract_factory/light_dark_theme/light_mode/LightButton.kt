package design_patterns.abstract_factory.light_dark_theme.light_mode

import design_patterns.abstract_factory.light_dark_theme.Button

class LightButton : Button {
    override fun render() = println("Render Light Button")
}