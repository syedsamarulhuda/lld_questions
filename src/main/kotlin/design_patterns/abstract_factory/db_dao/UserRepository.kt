package design_patterns.abstract_factory.db_dao

import design_patterns.abstract_factory.db_dao.commonMain.DatabaseFactory
import design_patterns.abstract_factory.db_dao.models.User

class UserRepository(
    databaseFactory: DatabaseFactory
) {

    private val userDao =
        databaseFactory.createUserDao()

    fun fetchUser(id: String): User {

        return userDao.getUser(id)
    }
}
