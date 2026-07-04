package design_patterns.abstract_factory.db_dao.androidMian

import design_patterns.abstract_factory.db_dao.commonMain.DatabaseFactory
import design_patterns.abstract_factory.db_dao.dao.PostDao
import design_patterns.abstract_factory.db_dao.dao.SettingsDao
import design_patterns.abstract_factory.db_dao.dao.UserDao

class RoomDatabaseFactory : DatabaseFactory {

    override fun createUserDao(): UserDao {

        return RoomUserDao()
    }

    override fun createPostDao(): PostDao {

        return RoomPostDao()
    }

    override fun createSettingsDao(): SettingsDao {

        return RoomSettingsDao()
    }
}
