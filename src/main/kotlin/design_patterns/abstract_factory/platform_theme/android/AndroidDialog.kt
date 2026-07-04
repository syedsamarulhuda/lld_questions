package design_patterns.abstract_factory.platform_theme.android

import design_patterns.abstract_factory.platform_theme.Dialog

class AndroidDialog : Dialog {
    override fun show() {
        println("Android Dialog Show.")
    }
}