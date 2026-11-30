// Task 1 - View and search community events (Member A)
// Keeps the logic for listing, searching and showing the details of events. The menu only calls these methods.
class StudentEventService(private val dataStore: DataStore) {

    // Shared with memberB: calculates the number of reservations and the remaining capacity
    private val reservationService = ReservationService(dataStore)

    fun getAllEvents(): List<CommunityEvent> {
        return dataStore.events
    }

    fun searchByTitle(text: String): List<CommunityEvent> {
        return searchEvents(text) { event -> event.title }
    }

    fun searchByCategory(text: String): List<CommunityEvent> {
        return searchEvents(text) { event -> event.category }
    }

    fun searchByOrganiser(text: String): List<CommunityEvent> {
        return searchEvents(text) { event -> event.organiser }
    }

    // Dates are stored like "14 Oct 2026", so the student can search the full date or part of it ("Oct")
    fun searchByDate(text: String): List<CommunityEvent> {
        return searchEvents(text) { event -> event.date }
    }

    // Reusable search used by all the search options.
    // "field" chooses which part of the event is compared (title, category, ...).
    // It is not case-sensitive and also matches part of the text, e.g. "python".
    private fun searchEvents(text: String, field: (CommunityEvent) -> String): List<CommunityEvent> {
        val searchText = text.trim()
        return dataStore.events.filter { event -> field(event).contains(searchText, ignoreCase = true) }
    }

    fun getRemainingCapacity(event: CommunityEvent): Int {
        return reservationService.remainingCapacity(event.eventId)
    }

    // Status shown to the student: Upcoming, Full, Completed or Cancelled.
    // "Full" is worked out from the reservations - the stored status is NOT changed
    // (agreed with memberB, so an upcoming event that is full can still be cancelled in Task 6).
    fun getDisplayStatus(event: CommunityEvent): String {
        if (event.status == "Upcoming" && getRemainingCapacity(event) <= 0) {
            return "Full"
        }
        return event.status
    }

    // Finds one event by its ID ("e001" also works). Returns null if it does not exist.
    fun findEventById(eventId: String): CommunityEvent? {
        return dataStore.events.find { event -> event.eventId.equals(eventId.trim(), ignoreCase = true) }
    }

    // Prints a list of events as a table (used by "view all" and later by the searches)
    fun displayEventList(events: List<CommunityEvent>) {
        if (events.isEmpty()) {
            println("No events found.")
            return
        }

        println()
        println(
            "ID".padEnd(6) + "Title".padEnd(31) + "Category".padEnd(14) +
                    "Organiser".padEnd(15) + "Date".padEnd(13) + "Time".padEnd(7) + "Status"
        )
        println("-".repeat(96))

        for (event in events) {
            println(
                event.eventId.padEnd(6) + event.title.padEnd(31) + event.category.padEnd(14) +
                        event.organiser.padEnd(15) + event.date.padEnd(13) + event.time.padEnd(7) + getDisplayStatus(event)
            )
        }

        println("${events.size} event(s) found.")
    }

    // Shows all the information the brief asks for about one event.
    // The number of reservations and the remaining capacity are calculated, not stored.
    fun displayEventDetails(event: CommunityEvent) {
        println()
        println("===== EVENT DETAILS =====")
        println("Event ID: ${event.eventId}")
        println("Title: ${event.title}")
        println("Category: ${event.category}")
        println("Organiser: ${event.organiser}")
        println("Date: ${event.date}")
        println("Time: ${event.time}")
        println("Location: ${event.location}")
        println("Maximum capacity: ${event.maxCapacity}")
        println("Number of reservations: ${reservationService.countReservations(event.eventId)}")
        println("Remaining capacity: ${getRemainingCapacity(event)}")
        println("Status: ${getDisplayStatus(event)}")
    }
}
