package design_patterns.abstract_factory.platform_theme.ios

import design_patterns.abstract_factory.platform_theme.Dialog

class IosDialog : Dialog {//In KMM this will actual
    override fun show() {
        println("iOS Dialog Show.")
    }
}