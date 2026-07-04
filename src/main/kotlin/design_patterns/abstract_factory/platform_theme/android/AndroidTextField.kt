package design_patterns.abstract_factory.platform_theme.android

import design_patterns.abstract_factory.platform_theme.TextField

class AndroidTextField : TextField {
    override fun focus() {
        println("Android Text Field Focused")
    }
}