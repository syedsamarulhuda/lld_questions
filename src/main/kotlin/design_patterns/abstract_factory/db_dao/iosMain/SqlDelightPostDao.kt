package design_patterns.abstract_factory.db_dao.iosMain

import design_patterns.abstract_factory.db_dao.dao.PostDao
import design_patterns.abstract_factory.db_dao.models.Post

class SqlDelightPostDao : PostDao {

    override fun getPosts(userId: String): List<Post> {

        println("SQLDELIGHT -> Fetch Posts")

        return listOf(
            Post("2", "SQL Post")
        )
    }
}