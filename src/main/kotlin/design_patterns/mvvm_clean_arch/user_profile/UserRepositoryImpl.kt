package design_patterns.mvvm_clean_arch.user_profile

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first

class UserRepositoryImpl(
    private val remote: RemoteDataSource,
    private val local: LocalDataSource
) : UserRepository {

    override fun observeUser(
        userId: String
    ): Flow<User?> {
        return local.observeUser(userId)
    }

    override suspend fun refreshUser(
        userId: String
    ) {
        val remoteUser = remote.fetchUser(userId)
        local.saveUser(remoteUser)
    }

    override suspend fun updateName(
        userId: String,
        newName: String
    ): Result<Unit> {

        val oldUser = local.observeUser(userId)
            .first() ?: return Result.failure(
            Exception("User not found")
        )

        // optimistic update
        local.updateUser(
            oldUser.copy(
                name = newName
            )
        )

        return try {

            remote.updateUserName(
                userId,
                newName
            )

            Result.success(Unit)

        } catch (e: Exception) {

            // rollback
            local.updateUser(oldUser)

            Result.failure(e)
        }
    }
}