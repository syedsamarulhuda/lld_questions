package design_patterns.mvvm_clean_arch.user_profile

import kotlinx.coroutines.flow.Flow

class FetchUserProfileUseCase(
    private val repository: UserRepository
) {

    operator fun invoke(
        userId: String
    ): Flow<User?> {
        return repository.observeUser(userId)
    }
}