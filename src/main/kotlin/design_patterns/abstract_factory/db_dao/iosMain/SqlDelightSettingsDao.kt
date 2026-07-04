package design_patterns.abstract_factory.db_dao.iosMain

import design_patterns.abstract_factory.db_dao.dao.SettingsDao

class SqlDelightSettingsDao : SettingsDao {

    override fun isDarkMode(): Boolean {

        println("SQLDELIGHT -> Read Theme")

        return false
    }

    override fun saveTheme(enabled: Boolean) {

        println(
            "SQLDELIGHT -> Save Theme = $enabled"
        )
    }
}
