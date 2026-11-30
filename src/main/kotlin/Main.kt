fun main() {
    val dataStore = DataStore()

    println("Students: ${dataStore.students.size}")
    println("Administrators: ${dataStore.administrators.size}")
    println("Events: ${dataStore.events.size}")
    println("Reservations: ${dataStore.reservations.size}")

    val reservationService = ReservationService(dataStore)

    println("Number of reservations:")
    println("E001: ${reservationService.countReservations("E001")}")
    println("E002: ${reservationService.countReservations("E002")}")
    println("E003: ${reservationService.countReservations("E003")}")

    println("Remaining capacity:")
    println("E001: ${reservationService.remainingCapacity("E001")}")
    println("E002: ${reservationService.remainingCapacity("E002")}")
    println("E003: ${reservationService.remainingCapacity("E003")}")

    val eventService = EventService(dataStore)

    eventService.displayAllEvents()

    eventService.displayUpcomingEvents()

    eventService.displayCompletedEvents()

    eventService.displayCancelledEvents()
}