package design_patterns.abstract_factory.db_dao.commonMain

import design_patterns.abstract_factory.db_dao.dao.PostDao
import design_patterns.abstract_factory.db_dao.dao.SettingsDao
import design_patterns.abstract_factory.db_dao.dao.UserDao

interface DatabaseFactory {

    fun createUserDao(): UserDao

    fun createPostDao(): PostDao

    fun createSettingsDao(): SettingsDao
}
