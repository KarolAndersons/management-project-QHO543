// Console menu for Member A (student functionality, Tasks 1-3).
// This is the only class that reads from the keyboard - the logic is in the service classes.
class StudentMenu(private val dataStore: DataStore) {

    private val eventService = StudentEventService(dataStore)

    fun start() {
        var running = true

        while (running) {
            println()
            println("===== CAMPUS COMMUNITY - STUDENT MENU =====")
            println("1. View and search community events")
            println("2. Make an event reservation")
            println("3. View and cancel my reservations")
            println("0. Exit")
            print("Choose an option: ")

            when (readln().trim()) {
                "1" -> viewAndSearchEvents()
                "2" -> println("Task 2 - Make a reservation (not implemented yet)")
                "3" -> println("Task 3 - View and cancel reservations (not implemented yet)")
                "0" -> running = false
                else -> println("Invalid option. Please choose 1, 2, 3 or 0.")
            }
        }

        println("Goodbye!")
    }

    // ---------- Task 1: view and search community events ----------
    private fun viewAndSearchEvents() {
        var back = false

        while (!back) {
            println()
            println("===== VIEW AND SEARCH EVENTS =====")
            println("1. View all events")
            println("2. Search by title")
            println("3. Search by category")
            println("4. Search by organiser")
            println("5. Search by date (e.g. 14 Oct 2026 or Oct)")
            println("0. Back to main menu")
            print("Choose an option: ")

            when (readln().trim()) {
                "1" -> eventService.displayEventList(eventService.getAllEvents())
                "2" -> eventService.displayEventList(eventService.searchByTitle(readSearchText("title")))
                "3" -> eventService.displayEventList(eventService.searchByCategory(readSearchText("category")))
                "4" -> eventService.displayEventList(eventService.searchByOrganiser(readSearchText("organiser")))
                "5" -> eventService.displayEventList(eventService.searchByDate(readSearchText("date")))
                "0" -> back = true
                else -> println("Invalid option.")
            }
        }
    }

    // Asks for the search text and does not accept an empty one
    private fun readSearchText(field: String): String {
        print("Enter the $field to search for: ")
        var text = readln().trim()

        while (text.isEmpty()) {
            println("Search text cannot be empty.")
            print("Enter the $field to search for: ")
            text = readln().trim()
        }

        return text
    }
}
