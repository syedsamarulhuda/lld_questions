package design_patterns.mvvm_clean_arch.user_profile

sealed class UserProfileUiState {

    object Loading : UserProfileUiState()

    data class Success(
        val user: User
    ) : UserProfileUiState()

    data class Error(
        val message: String
    ) : UserProfileUiState()
}