package design_patterns.decorater.adobe_editor

class ColorDecorator(private val formatter: TextFormatter, private val color: String) : TextFormatter {

    override fun format(): String {
        return "<color=$color>${formatter.format()}</color>"
    }
}