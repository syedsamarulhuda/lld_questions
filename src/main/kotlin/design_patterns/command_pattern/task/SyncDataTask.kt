package design_patterns.command_pattern.task

class SyncDataTask(
    override val taskId: Int,
    private val syncData: String
) : Command {
    override var status: TaskStatus = TaskStatus.Pending

    override suspend fun execute() {
        status = TaskStatus.Running
        println("Sync Data Logic")
        status = TaskStatus.Completed
    }

    override fun cancel() {
        status = TaskStatus.Cancelled
    }

    override fun retry() {
        status = TaskStatus.Pending
    }
}