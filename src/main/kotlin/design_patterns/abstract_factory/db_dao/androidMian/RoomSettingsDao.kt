package design_patterns.abstract_factory.db_dao.androidMian

import design_patterns.abstract_factory.db_dao.dao.SettingsDao

class RoomSettingsDao : SettingsDao {

    override fun isDarkMode(): Boolean {

        println("ROOM -> Read Theme")

        return true
    }

    override fun saveTheme(enabled: Boolean) {

        println(
            "ROOM -> Save Theme = $enabled"
        )
    }
}