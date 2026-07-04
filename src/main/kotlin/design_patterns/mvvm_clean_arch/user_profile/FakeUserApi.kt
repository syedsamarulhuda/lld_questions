package design_patterns.mvvm_clean_arch.user_profile

import kotlinx.coroutines.delay

class FakeUserApi : UserApi {

    private var user = UserDto(
        id = "1212",
        name = "Samar",
        email = "samar@test.com",
        avatar = "avatar.png"
    )

    override suspend fun getUser(
        userId: String
    ): UserDto {

        delay(1000) // simulate network call

        return user
    }

    override suspend fun updateUser(
        userId: String,
        name: String
    ): UserDto {

        delay(1000) // simulate API latency

        user = user.copy(
            name = name
        )

        return user
    }
}