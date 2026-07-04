package design_patterns.builder.alertBuilder

class AlertDialog private constructor(
    val title: String?,
    val message: String?,
    val icon: String?,
    val primaryAction: String?,
    val secondaryAction: String?,
    val dismissible: Boolean,
    private val primaryButtonAction: (() -> Unit)? = null,
    private val secondaryButtonAction: (() -> Unit)? = null
) {

    fun show() {

        title?.let {
            println("Title: $it")
        }

        message?.let {
            println("Message: $it")
        }

        icon?.let {
            println("Icon: $it")
        }

        primaryAction?.let {
            println("Positive Button: $it")
        }

        secondaryAction?.let {
            println("Negative Button: $it")
        }

        dismissible?.let {
            println("Dismissible: $it")
        }

        primaryAction?.let {
            println("Positive Button: $it")
            primaryButtonAction?.invoke() // ← add this
        }

        secondaryAction?.let {
            println("Negative Button: $it")
            secondaryButtonAction?.invoke() // ← add this
        }

    }

    class Builder(
    ) {
        private var title: String? = null
        private var message: String? = null
        private var icon: String? = null
        private var primaryAction: String? = null
        private var secondaryAction: String? = null
        private var dismissible: Boolean = true
        private var primaryButtonAction: (() -> Unit)? = null
        private var secondaryButtonAction: (() -> Unit)? = null


        fun title(title: String): Builder {
            this.title = title
            return this
        }

        fun message(message: String): Builder {
            this.message = message
            return this
        }

        fun icon(icon: String): Builder {
            this.icon = icon
            return this
        }

        fun primaryAction(text: String, action: () -> Unit) = apply {
            this.primaryAction = text
            this.primaryButtonAction = action
        }

        fun secondaryAction(text: String, action: () -> Unit) = apply {
            this.secondaryAction = text
            this.secondaryButtonAction = action
        }

        fun dismissible(dismissible: Boolean) = apply {
            this.dismissible = dismissible
        }

        fun build(): AlertDialog {
            require(!message.isNullOrBlank()) { "Message is required" }
            return AlertDialog(
                title = title,
                message = message,
                icon = icon,
                primaryAction = primaryAction,
                secondaryAction = secondaryAction,
                dismissible = dismissible,
                primaryButtonAction = primaryButtonAction,
                secondaryButtonAction = secondaryButtonAction
            )
        }
    }
}