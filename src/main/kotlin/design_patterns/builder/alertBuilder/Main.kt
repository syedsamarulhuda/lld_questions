package design_patterns.builder.alertBuilder

fun main() {

    val dialog = AlertDialog.Builder()
        .title("Delete File")
        .message("Are you sure you want to delete this file?")
        .icon("warning_icon")
        .primaryAction("Delete") { println("File deleted!") }
        .secondaryAction("Cancel") { println("Cancelled!") }
        .dismissible(false)
        .build()

    dialog.show()
}