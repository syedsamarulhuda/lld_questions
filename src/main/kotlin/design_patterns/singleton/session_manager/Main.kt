package design_patterns.singleton.session_manager

fun main() {

    val viewModel = ScreenViewModel()

    val userProfile = UserProfile(
        "1",
        "Samar",
        "test@email.com"
    )
    viewModel.login(
        token = "abc123", userProfile = userProfile, permissions = listOf(
            "READ",
            "WRITE"
        )
    )

    viewModel.logout()

    viewModel.destroy()


}