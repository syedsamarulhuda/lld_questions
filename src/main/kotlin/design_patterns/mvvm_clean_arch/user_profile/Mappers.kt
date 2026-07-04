package design_patterns.mvvm_clean_arch.user_profile

fun UserEntity.toDomain(): User {
    return User(
        id,
        name,
        email,
        avatar
    )
}

fun User.toEntity(): UserEntity {
    return UserEntity(
        id,
        name,
        email,
        avatar
    )
}