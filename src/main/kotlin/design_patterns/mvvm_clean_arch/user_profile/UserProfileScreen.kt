package design_patterns.mvvm_clean_arch.user_profile

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch


class UserProfileScreen(
    private val viewModel: UserProfileViewModel,
    private val scope: CoroutineScope
) {

    fun observeUiState() {
        scope.launch {
            viewModel.uiState.collect { state ->
                when (state) {
                    is UserProfileUiState.Loading -> {
                        println("Loading...")
                    }

                    is UserProfileUiState.Success -> {
                        println("User: ${state.user.name}")
                    }

                    is UserProfileUiState.Error -> {
                        println("Error: ${state.message}")
                    }
                }
            }
        }
    }

}