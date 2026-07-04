package design_patterns.decorater.adobe_editor

class PlainText(private val text: String) : TextFormatter {
    override fun format() = text
}