package design_patterns.abstract_factory.light_dark_theme.dark_mode

import design_patterns.abstract_factory.light_dark_theme.Button

class DarkButton : Button {
    override fun render() = println("Render Dark Button")
}