package design_patterns.abstract_factory.db_dao.androidMian

import design_patterns.abstract_factory.db_dao.dao.UserDao
import design_patterns.abstract_factory.db_dao.models.User

class RoomUserDao : UserDao {

    override fun getUser(id: String): User {
        println("ROOM -> Fetch User")

        return User(id, "Room User")
    }

    override fun saveUser(user: User) {
        println("ROOM -> Save User $user")
    }
}