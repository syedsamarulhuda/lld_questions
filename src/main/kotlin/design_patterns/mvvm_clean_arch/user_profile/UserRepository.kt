package design_patterns.mvvm_clean_arch.user_profile

import kotlinx.coroutines.flow.Flow

interface UserRepository {

    fun observeUser(
        userId: String
    ): Flow<User?>

    suspend fun refreshUser(
        userId: String
    )

    suspend fun updateName(
        userId: String,
        newName: String
    ): Result<Unit>
}