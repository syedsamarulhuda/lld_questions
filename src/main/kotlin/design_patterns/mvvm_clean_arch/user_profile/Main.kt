package design_patterns.mvvm_clean_arch.user_profile

import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking

fun main() = runBlocking {

    // Data layer
    val userApi = FakeUserApi()
    val userDao = InMemoryUserDao()

    val remoteDataSource =
        RemoteDataSource(userApi)

    val localDataSource =
        LocalDataSource(userDao)

    // Repository
    val repository =
        UserRepositoryImpl(
            remoteDataSource,
            localDataSource
        )

    // UseCases
    val fetchUserProfile =
        FetchUserProfileUseCase(repository)

    val refreshUserProfile =
        RefreshUserProfileUseCase(repository)

    val updateUserName =
        UpdateUserNameUseCase(repository)

    // ViewModel
    val viewModel =
        UserProfileViewModel(
            fetchUserProfile,
            refreshUserProfile,
            updateUserName
        )

    // UI
    val screen =
        UserProfileScreen(
            viewModel,
            this
        )

    screen.observeUiState()

    viewModel.loadUser("1212")

    delay(3000)

    viewModel.clear()
}