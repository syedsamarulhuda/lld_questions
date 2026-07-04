package design_patterns.abstract_factory.db_dao.dao

import design_patterns.abstract_factory.db_dao.models.User

interface UserDao {
    fun getUser(id: String): User
    fun saveUser(user: User)
}
