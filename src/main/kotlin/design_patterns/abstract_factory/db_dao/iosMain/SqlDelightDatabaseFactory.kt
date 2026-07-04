package design_patterns.abstract_factory.db_dao.iosMain

import design_patterns.abstract_factory.db_dao.commonMain.DatabaseFactory
import design_patterns.abstract_factory.db_dao.dao.PostDao
import design_patterns.abstract_factory.db_dao.dao.SettingsDao
import design_patterns.abstract_factory.db_dao.dao.UserDao

class SqlDelightDatabaseFactory : DatabaseFactory {

    override fun createUserDao(): UserDao {

        return SqlDelightUserDao()
    }

    override fun createPostDao(): PostDao {

        return SqlDelightPostDao()
    }

    override fun createSettingsDao(): SettingsDao {

        return SqlDelightSettingsDao()
    }
}