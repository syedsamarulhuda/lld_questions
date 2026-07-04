package design_patterns.abstract_factory.db_dao

import design_patterns.abstract_factory.db_dao.models.User

class GetUserUseCase(
    private val repository: UserRepository
) {

    operator fun invoke(
        id: String
    ): User {

        return repository.fetchUser(id)
    }
}
