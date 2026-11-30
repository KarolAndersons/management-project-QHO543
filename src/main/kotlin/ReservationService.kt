class ReservationService(val dataStore: DataStore) {

    fun countReservations(eventId: String): Int {
        return dataStore.reservations.count {
            it.eventId == eventId &&
                    (it.status == "Active" || it.status == "Completed")
        }
    }

    fun remainingCapacity(eventId: String): Int {
        val event = dataStore.events.find {
            it.eventId == eventId
        } ?: return 0

        return event.maxCapacity - countReservations(eventId)
    }
}