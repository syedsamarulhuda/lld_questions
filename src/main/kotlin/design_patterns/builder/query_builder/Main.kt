package design_patterns.builder.query_builder

import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking



fun main() {
    runBlocking {
        val viewModel = FeatureViewModel()
        viewModel.buildQuery(tableName = "users")

        delay(1000)
        viewModel.clear()
    }
}