package design_patterns.mvvm_clean_arch.user_profile

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

class InMemoryUserDao : UserDao {

    private val users =
        MutableStateFlow<UserEntity?>(null)

    override fun observeUser(
        userId: String
    ): Flow<UserEntity?> = users

    override suspend fun insert(
        user: UserEntity
    ) {
        users.value = user
    }

    override suspend fun update(
        user: UserEntity
    ) {
        users.value = user
    }
}