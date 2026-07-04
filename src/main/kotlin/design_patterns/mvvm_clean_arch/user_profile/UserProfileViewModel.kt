package design_patterns.mvvm_clean_arch.user_profile

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class UserProfileViewModel(
    private val fetchUserProfile: FetchUserProfileUseCase,
    private val refreshUserProfile: RefreshUserProfileUseCase,
    private val updateUserName: UpdateUserNameUseCase
) {
    private val scope = CoroutineScope(Dispatchers.Default)

    private val _uiState = MutableStateFlow<UserProfileUiState>(UserProfileUiState.Loading)

    val uiState =
        _uiState.asStateFlow()


    fun loadUser(
        userId: String
    ) {

        scope.launch {

            fetchUserProfile(userId)
                .collect { user ->

                    if (user != null) {
                        _uiState.value =
                            UserProfileUiState.Success(user)
                    }
                }
        }

        scope.launch {

            try {

                _uiState.value =
                    UserProfileUiState.Loading

                refreshUserProfile(userId)

            } catch (e: Exception) {

                _uiState.value =
                    UserProfileUiState.Error(
                        e.message ?: "Unknown Error"
                    )
            }
        }
    }

    fun updateName(
        userId: String,
        newName: String
    ) {

        scope.launch {

            val result =
                updateUserName(
                    userId,
                    newName
                )

            result.onFailure {

                _uiState.value =
                    UserProfileUiState.Error(
                        "Failed to update profile"
                    )
            }
        }
    }

    fun clear() {
        scope.cancel()
    }
}