class RoleBasedAccessPolicy : AccessPolicy {

    override fun canAccess(person: Person, facility: Facility): Boolean {
        return when (person.role) {
            Role.STUDENT -> facility !is Laboratory
            Role.LECTURER -> true
            Role.STAFF -> true
        }
    }
}
