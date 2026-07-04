package design_patterns.mvvm_clean_arch.user_profile

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class LocalDataSource(
    private val dao: UserDao
) {

    fun observeUser(
        userId: String
    ): Flow<User?> {
        return dao.observeUser(userId)
            .map { it?.toDomain() }
    }

    suspend fun saveUser(
        user: User
    ) {
        dao.insert(user.toEntity())
    }

    suspend fun updateUser(
        user: User
    ) {
        dao.update(user.toEntity())
    }
}