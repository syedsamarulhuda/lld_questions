package design_patterns.mvvm_clean_arch.user_profile

class RefreshUserProfileUseCase(
    private val repository: UserRepository
) {

    suspend operator fun invoke(
        userId: String
    ) {
        repository.refreshUser(userId)
    }
}