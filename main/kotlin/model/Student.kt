class Student(
    id: String,
    name: String,
    val group: String
) : Person(id, name, Role.STUDENT) {

    override fun getAccessLevel(): String {
        return "Limited access for students"
    }
}
