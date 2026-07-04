package design_patterns.decorater.adobe_editor

class ItalicDecorator(private val formatter: TextFormatter) : TextFormatter {

    override fun format(): String {
        return "<i>${formatter.format()}</i>"
    }
}