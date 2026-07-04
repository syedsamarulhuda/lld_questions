package design_patterns.mvvm_clean_arch.user_profile

import kotlinx.coroutines.flow.Flow

//Mock Interface  Room will be used
//@Dao
interface UserDao {

    //@Query("SELECT * FROM users WHERE id = :userId")
    fun observeUser(userId: String): Flow<UserEntity?>

    //@Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(user: UserEntity)

    //@Update
    suspend fun update(user: UserEntity)
}