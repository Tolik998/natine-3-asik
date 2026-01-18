interface AccessPolicy {
    fun canAccess(person: Person, facility: Facility): Boolean
}
