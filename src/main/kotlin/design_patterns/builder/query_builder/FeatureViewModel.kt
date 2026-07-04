package design_patterns.builder.query_builder

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch

class FeatureViewModel {

    private val scope = CoroutineScope(Dispatchers.Default)
        // These will called from there respect DAO and will be accessed  via Repository
    fun buildQuery(tableName: String) {
        scope.launch {
            val selectQuery = QueryBuilder(tableName)
                .select("id", "name", "email")
                .where("age > 18")
                .where("city = 'Noida'")
                .orderBy("name", SortOrder.ASC)
                .limit(20)
                .offset(0)
                .buildSelectSql()

            println("Select Query is->  $selectQuery")

            val insertQuery = QueryBuilder("users")
                .value("name", "Samar")
                .value("email", "samar@gmail.com")
                .value("age", 30)
                .buildInsertSql()

            println("Insert Query is->  $insertQuery")
        }
    }

    fun clear() {
        scope.cancel()
    }
}