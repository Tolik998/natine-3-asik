class Lecturer(
    id: String,
    name: String,
    val department: String
) : Person(id, name, Role.LECTURER) {

    override fun getAccessLevel(): String {
        return "Extended access for lecturers"
    }
}
