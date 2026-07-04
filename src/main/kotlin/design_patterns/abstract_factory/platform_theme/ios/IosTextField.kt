package design_patterns.abstract_factory.platform_theme.ios

import design_patterns.abstract_factory.platform_theme.TextField

class IosTextField: TextField {//In KMM this will actual
    override fun focus() {
        println("iOS Text Field Focused")
    }
}