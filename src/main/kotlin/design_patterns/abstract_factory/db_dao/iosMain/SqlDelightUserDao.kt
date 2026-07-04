package design_patterns.abstract_factory.db_dao.iosMain

import design_patterns.abstract_factory.db_dao.dao.UserDao
import design_patterns.abstract_factory.db_dao.models.User

class SqlDelightUserDao : UserDao {

    override fun getUser(id: String): User {

        println("SQLDELIGHT -> Fetch User")

        return User(id, "SQL User")
    }

    override fun saveUser(user: User) {

        println(
            "SQLDELIGHT -> Save User $user"
        )
    }
}