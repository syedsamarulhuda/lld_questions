package design_patterns.abstract_factory.platform_theme.android

import design_patterns.abstract_factory.platform_theme.Button

class AndroidButton: Button {
    override fun render() {
        println("Android Render Button")
    }
}