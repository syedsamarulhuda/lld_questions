package design_patterns.composite_pattern.filesystemcomponent

fun main() {
    // Build tree
    val root = Folder("root")
    
    val documents = Folder("documents")
    documents.add(File("resume.pdf", 100))
    documents.add(File("cover_letter.pdf", 200))
    
    val images = Folder("images")
    images.add(File("photo.jpg", 150))
    images.add(File("avatar.png", 50))
    
    root.add(documents)
    root.add(images)
    
    // Display tree
    root.display()
    
    // Size
    println("\nTotal size: ${root.size()} KB")
    
    // Search
    val found = root.search("resume.pdf")
    println("\nSearch 'resume.pdf': ${found?.name ?: "not found"}")
    
    val notFound = root.search("missing.txt")
    println("Search 'missing.txt': ${notFound?.name ?: "not found"}")
}