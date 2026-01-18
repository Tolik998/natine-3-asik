class AccessManager(
    private val accessPolicy: AccessPolicy
) {
    private val grantedAccess = mutableMapOf<Person, MutableList<Facility>>()

    fun grantAccess(person: Person, facility: Facility) {
        if (accessPolicy.canAccess(person, facility)) {
            grantedAccess.getOrPut(person) { mutableListOf() }.add(facility)
        }
    }

    fun revokeAccess(person: Person, facility: Facility) {
        grantedAccess[person]?.remove(facility)
    }

    fun hasAccess(person: Person, facility: Facility): Boolean {
        return grantedAccess[person]?.contains(facility) == true
    }
}
