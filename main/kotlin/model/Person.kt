abstract class Person(
    val id: String,
    val name: String,
    val role: Role
) {
    abstract fun getAccessLevel(): String
}
