package design_patterns.abstract_factory.db_dao.dao

import design_patterns.abstract_factory.db_dao.models.Post

interface PostDao {
    fun getPosts(userId: String): List<Post>
}
