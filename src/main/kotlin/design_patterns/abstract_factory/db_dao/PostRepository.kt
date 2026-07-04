package design_patterns.abstract_factory.db_dao

import design_patterns.abstract_factory.db_dao.commonMain.DatabaseFactory
import design_patterns.abstract_factory.db_dao.models.Post

class PostRepository(
    databaseFactory: DatabaseFactory
) {

    private val postDao =
        databaseFactory.createPostDao()

    fun fetchPosts(
        userId: String
    ): List<Post> {

        return postDao.getPosts(userId)
    }
}
