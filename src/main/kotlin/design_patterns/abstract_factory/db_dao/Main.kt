package design_patterns.abstract_factory.db_dao

import design_patterns.abstract_factory.db_dao.commonMain.DatabaseFactoryProvider

fun main() {
    val databaseFactory = DatabaseFactoryProvider.provide()
    val repository = UserRepository(databaseFactory)
    val useCase = GetUserUseCase(repository)

     val user = useCase("101")
    println(user.name)
}