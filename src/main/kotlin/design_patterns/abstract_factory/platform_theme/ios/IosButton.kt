package design_patterns.abstract_factory.platform_theme.ios

import design_patterns.abstract_factory.platform_theme.Button

class IosButton: Button {//In KMM this will actual
    override fun render() {
        println("iOS Render Button")
    }
}