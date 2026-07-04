package design_patterns.composite_pattern.menu_system

fun main() {
    val fileMenu = Menu("File")
    fileMenu.add(MenuItem("New Document"))
    fileMenu.add(MenuItem("Open"))

    val exportMenu = Menu("Export As")
    exportMenu.add(MenuItem("PDF"))
    exportMenu.add(MenuItem("Word"))
    exportMenu.add(MenuItem("PNG"))

    fileMenu.add(exportMenu)
    fileMenu.add(MenuItem("Print"))

    val editMenu = Menu("Edit")
    editMenu.add(MenuItem("Undo"))
    editMenu.add(MenuItem("Redo"))

    val rootMenu = Menu("Adobe Acrobat")
    rootMenu.add(fileMenu)
    rootMenu.add(editMenu)

    rootMenu.render()

    println("\nSearch 'PDF': ${rootMenu.findByTitle("PDF")?.title}")
    println("Search 'missing': ${rootMenu.findByTitle("missing")?.title ?: "not found"}")

    println("\nDisabling Export As:")
    exportMenu.disable()
    rootMenu.render()
}