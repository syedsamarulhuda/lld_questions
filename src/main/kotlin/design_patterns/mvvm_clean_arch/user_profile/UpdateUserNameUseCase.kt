package design_patterns.mvvm_clean_arch.user_profile

class UpdateUserNameUseCase(
    private val repository: UserRepository
) {

    suspend operator fun invoke(
        userId: String,
        newName: String
    ): Result<Unit> {
        return repository.updateName(
            userId,
            newName
        )
    }
}