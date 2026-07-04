package design_patterns.builder.query_builder

class QueryBuilder(private val tableName: String) {

    private val columnList = mutableListOf<String>()
    private val conditionList = mutableListOf<String>()
    private var orderBy: String? = null
    private var sortOrder: SortOrder = SortOrder.ASC
    private var limit: Int? = null
    private var offset: Int? = null

    private val insertValues = linkedMapOf<String, Any>()

    fun select(vararg columns: String): QueryBuilder {
        columnList.addAll(columns)
        return this
    }

    fun where(condition: String): QueryBuilder {
        conditionList.add(condition)
        return this
    }

    fun orderBy(
        column: String,
        order: SortOrder
    ): QueryBuilder {
        orderBy = column
        sortOrder = order
        return this
    }

    fun limit(value: Int): QueryBuilder {
        limit = value
        return this
    }

    fun offset(value: Int): QueryBuilder {
        offset = value
        return this
    }

    fun value(
        column: String,
        value: Any
    ): QueryBuilder {
        insertValues[column] = value
        return this
    }



    fun buildSelectSql(): String {

        require(tableName.isNotBlank()) { "Table name cannot be empty" }

        val columns = if (columnList.isEmpty()) "*" else columnList.joinToString(",")

        val builder = StringBuilder()

        builder.append("SELECT ")
        builder.append(columns)
        builder.append(" FROM ")
        builder.append(tableName)
        if(conditionList.isNotEmpty()) {
            builder.append(" WHERE ")
            builder.append(conditionList.joinToString(" AND "))
        }
        orderBy?.let {
            builder.append(
                " ORDER BY $it $sortOrder"
            )
        }

        limit?.let {
            builder.append(" LIMIT $it")
        }

        offset?.let {
            builder.append(" OFFSET $it")
        }
        builder.append(";")

        return builder.toString()
    }

    fun buildInsertSql(): String {

        require(insertValues.isNotEmpty()) {
            "No values provided for insert"
        }

        val columns = insertValues.keys.joinToString(", ")

        val values = insertValues.values.joinToString(", ") {
            when (it) {
                is String -> "'$it'"
                else -> it.toString()
            }
        }

        return """
            INSERT INTO $tableName ($columns)
            VALUES ($values);
        """.trimIndent()
    }
}