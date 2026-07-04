package design_patterns.composite_pattern.filesystemcomponent

// Both File and Folder implement this
interface FileSystemComponent {
    val name: String
    fun size(): Int
    fun display(indent: String = "")
    fun search(name: String): FileSystemComponent?
}