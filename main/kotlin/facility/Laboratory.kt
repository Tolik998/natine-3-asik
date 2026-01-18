class Laboratory(
    id: String,
    name: String,
    capacity: Int,
    val hasEquipment: Boolean
) : Room(id, name, capacity)
