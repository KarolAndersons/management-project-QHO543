// Task 1 - View and search community events (Member A)
// Keeps the logic for listing events. The menu only calls these methods.
class StudentEventService(private val dataStore: DataStore) {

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
                        event.organiser.padEnd(15) + event.date.padEnd(13) + event.time.padEnd(7) + event.status
            )
        }

        println("${events.size} event(s) found.")
    }
}
