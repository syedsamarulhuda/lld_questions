package design_patterns.abstract_factory.db_dao.androidMian

import design_patterns.abstract_factory.db_dao.dao.PostDao
import design_patterns.abstract_factory.db_dao.models.Post

class RoomPostDao : PostDao {

    override fun getPosts(userId: String): List<Post> {

        println("ROOM -> Fetch Posts")

        return listOf(
            Post("1", "Room Post")
        )
    }
}