fun main() {
    val dataStore = DataStore()
    val eventService = EventService(dataStore)

    println("===== BEFORE CANCELLATION =====")
    eventService.displayAllEvents()

    println("===== RESERVATIONS BEFORE CANCELLATION =====")
    for (reservation in dataStore.reservations) {
        println("${reservation.reservationId} | ${reservation.eventId} | ${reservation.status}")
    }

    eventService.cancelEvent()

    println("===== AFTER CANCELLATION =====")
    eventService.displayAllEvents()

    println("===== RESERVATIONS AFTER CANCELLATION =====")
    for (reservation in dataStore.reservations) {
        println("${reservation.reservationId} | ${reservation.eventId} | ${reservation.status}")
    }

    eventService.displayUpcomingEvents()
    eventService.displayCancelledEvents()
}