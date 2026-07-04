package design_patterns.abstract_factory.db_dao.dao

interface SettingsDao {
    fun isDarkMode(): Boolean
    fun saveTheme(enabled: Boolean)
}