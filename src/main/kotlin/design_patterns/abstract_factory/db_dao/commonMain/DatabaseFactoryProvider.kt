package design_patterns.abstract_factory.db_dao.commonMain

import design_patterns.abstract_factory.db_dao.androidMian.RoomDatabaseFactory
import design_patterns.abstract_factory.db_dao.iosMain.SqlDelightDatabaseFactory

object DatabaseFactoryProvider { // this will be "expect"

    fun provide(): DatabaseFactory {

        return when (
            AppConfig.databaseType
        ) {
            DatabaseType.ROOM ->
                RoomDatabaseFactory()

            DatabaseType.SQLDELIGHT ->
                SqlDelightDatabaseFactory()
        }

    }
}
