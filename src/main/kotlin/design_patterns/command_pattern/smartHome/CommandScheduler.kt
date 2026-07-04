package design_patterns.command_pattern.smartHome

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class CommandScheduler {

    private val scope =
        CoroutineScope(
            Dispatchers.Default
        )

    fun schedule(
        command: Command,
        delayMs: Long
    ) {

        scope.launch {

            delay(delayMs)

            command.execute()
        }
    }
}