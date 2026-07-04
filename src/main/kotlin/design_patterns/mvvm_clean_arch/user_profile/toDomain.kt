package design_patterns.mvvm_clean_arch.user_profile

fun UserDto.toDomain(): User {
    return User(
        id = id,
        name = name,
        email = email,
        avatar = avatar
    )
}