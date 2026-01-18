class Staff(
    id: String,
    name: String,
    val position: String
) : Person(id, name, Role.STAFF) {

    override fun getAccessLevel(): String {
        return "Full access for staff"
    }
}
