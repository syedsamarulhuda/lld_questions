package design_patterns.decorater.adobe_editor

class BoldDecorator(private val formatter: TextFormatter) : TextFormatter {

    override fun format(): String {
        return "<b>${formatter.format()}</b>"
    }
}