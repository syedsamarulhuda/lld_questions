package design_patterns.mvvm_clean_arch.user_profile

//@Entity(tableName = "users")
data class UserEntity(
   // @PrimaryKey
    val id: String,
    val name: String,
    val email: String,
    val avatar: String
)