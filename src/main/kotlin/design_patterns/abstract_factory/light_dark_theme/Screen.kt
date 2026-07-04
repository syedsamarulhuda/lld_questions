package design_patterns.abstract_factory.light_dark_theme

class Screen(private val factory: UIComponentFactory) {

    init {
        build()
    }

  private  fun build() {
        val button = factory.createButton()
        val dialog = factory.createDialog()
        button.render()
        dialog.show()
    }
}
