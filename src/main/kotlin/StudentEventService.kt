// Task 1 - View and search community events (Member A)
// Keeps the logic for listing events. The menu only calls these methods.
class StudentEventService(private val dataStore: DataStore) {

    fun getAllEvents(): List<CommunityEvent> {
        return dataStore.events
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
