package design_patterns.command_pattern.task

class UploadFileTask(
    override val taskId: Int,
    private val filePath: String
) : Command {
    override var status: TaskStatus = TaskStatus.Pending
    
    override suspend fun execute() {
        status = TaskStatus.Running
        println("Upload File Logic")
        status = TaskStatus.Completed
    }
    
    override fun cancel() {
        status = TaskStatus.Cancelled
    }
    
    override fun retry() {
        status = TaskStatus.Pending
    }
}