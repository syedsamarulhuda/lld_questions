package design_patterns.builder.network_builder

import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking

fun main() {
    runBlocking {
        val viewModel = NetworkViewModel()
        viewModel.networkBuilder()

        delay(1000)
        viewModel.clear()
    }
}