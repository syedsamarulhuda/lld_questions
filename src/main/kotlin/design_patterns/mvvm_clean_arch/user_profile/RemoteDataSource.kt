package design_patterns.mvvm_clean_arch.user_profile

class RemoteDataSource(
    private val api: UserApi
) {

    suspend fun fetchUser(
        userId: String
    ): User {
        return api.getUser(userId).toDomain()
    }

    suspend fun updateUserName(
        userId: String,
        name: String
    ): User {
        return api.updateUser(
            userId,
            name
        ).toDomain()
    }
}