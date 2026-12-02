class AdminMenu(val dataStore: DataStore) {

    private val eventService = EventService(dataStore)

    fun start() {
        while (true) {
            println("\n===== ADMIN MENU =====")
            println("1. View community events")
            println("2. Add or edit event")
            println("3. Cancel event")
            println("0. Exit")

            print("Enter your choice: ")

            when (readln().trim()) {
                "1" -> viewEventsMenu()
                "2" -> manageEventsMenu()
                "3" -> eventService.cancelEvent()
                "0" -> {
                    println("Exiting admin menu.")
                    return
                }
                else -> println("Error: Invalid choice. Please try again.")
            }
        }
    }

    private fun viewEventsMenu() {
        while (true) {
            println("\n===== VIEW COMMUNITY EVENTS =====")
            println("1. All events")
            println("2. Upcoming events")
            println("3. Completed events")
            println("4. Cancelled events")
            println("0. Back to admin menu")

            print("Enter your choice: ")

            when (readln().trim()) {
                "1" -> eventService.displayAllEvents()
                "2" -> eventService.displayUpcomingEvents()
                "3" -> eventService.displayCompletedEvents()
                "4" -> eventService.displayCancelledEvents()
                "0" -> return
                else -> println("Error: Invalid choice. Please try again.")
            }
        }
    }

    private fun manageEventsMenu() {
        while (true) {
            println("\n===== ADD OR EDIT EVENT =====")
            println("1. Add new event")
            println("2. Edit existing event")
            println("0. Back to admin menu")

            print("Enter your choice: ")

            when (readln().trim()) {
                "1" -> eventService.addEvent()
                "2" -> eventService.editEvent()
                "0" -> return
                else -> println("Error: Invalid choice. Please try again.")
            }
        }
    }
}