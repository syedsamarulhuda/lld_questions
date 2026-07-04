package design_patterns.composite_pattern.filesystemcomponent

class File(
    override val name: String,
    private val fileSize: Int
) : FileSystemComponent {
    
    override fun size() = fileSize // just its own size
    
    override fun display(indent: String) {
        println("$indent📄 $name ($fileSize KB)")
    }
    
    override fun search(name: String): FileSystemComponent? {
        return if (this.name == name) this else null
    }
}