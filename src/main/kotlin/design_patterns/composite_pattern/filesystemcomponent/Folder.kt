package design_patterns.composite_pattern.filesystemcomponent

class Folder(
    override val name: String
) : FileSystemComponent {
    
    private val children = mutableListOf<FileSystemComponent>()
    
    fun add(component: FileSystemComponent) = children.add(component)
    fun remove(component: FileSystemComponent) = children.remove(component)
    
    // Recursive — adds up all children's sizes
    override fun size() = children.sumOf { it.size() }
    
    override fun display(indent: String) {
        println("$indent📁 $name (${size()} KB)")
        // Each child displays itself — recursion handles nesting
        children.forEach { it.display("$indent  ") }
    }
    
    override fun search(name: String): FileSystemComponent? {
        // Search children recursively
        children.forEach { child ->
            val result = child.search(name)
            if (result != null) return result
        }
        return null
    }
}