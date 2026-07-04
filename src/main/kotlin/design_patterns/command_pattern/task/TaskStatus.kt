package design_patterns.command_pattern.task

sealed class TaskStatus {
    object Pending : TaskStatus() {
        override fun toString() = "Pending"
    }
    object Running : TaskStatus() {
        override fun toString() = "Running"
    }
    object Completed : TaskStatus() {
        override fun toString() = "Completed"
    }
    object Cancelled : TaskStatus() {
        override fun toString() = "Cancelled"
    }
    data class Failed(val reason: String) : TaskStatus() {
        override fun toString() = "Failed: $reason"
    }
}