package design_patterns.mvvm_clean_arch.user_profile

interface UserApi {

    // This is mock interface we will use Retrofit in place of this
    suspend fun getUser(userId: String): UserDto
    suspend fun updateUser(userId: String, name: String): UserDto
}