class EventService(val dataStore: DataStore) {

    val reservationService = ReservationService(dataStore)

    fun displayEvent(event: CommunityEvent) {
        println("Event ID: ${event.eventId}")
        println("Title: ${event.title}")
        println("Category: ${event.category}")
        println("Organiser: ${event.organiser}")
        println("Date: ${event.date}")
        println("Time: ${event.time}")
        println("Location: ${event.location}")
        println("Maximum capacity: ${event.maxCapacity}")
        println("Number of reservations: ${reservationService.countReservations(event.eventId)}")
        println("Remaining capacity: ${reservationService.remainingCapacity(event.eventId)}")
        println("Status: ${event.status}")
        println("--------------------------------")
    }

    fun displayAllEvents() {
        println("===== ALL COMMUNITY EVENTS =====")

        for (event in dataStore.events) {
            displayEvent(event)
        }
    }

    fun displayUpcomingEvents() {
        println("===== UPCOMING EVENTS =====")

        for (event in dataStore.events) {
            if (event.status == "Upcoming") {
                displayEvent(event)
            }
        }
    }

    fun displayCompletedEvents() {
        println("===== COMPLETED EVENTS =====")

        for (event in dataStore.events) {
            if (event.status == "Completed") {
                displayEvent(event)
            }
        }
    }

    fun displayCancelledEvents() {
        println("===== CANCELLED EVENTS =====")

        for (event in dataStore.events) {
            if (event.status == "Cancelled") {
                displayEvent(event)
            }
        }
    }
}