// Console menu for Member A (student functionality, Tasks 1-3).
// This is the only class that reads from the keyboard - the logic will go in the service classes.
class StudentMenu(private val dataStore: DataStore) {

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
                "1" -> println("Task 1 - View and search events (not implemented yet)")
                "2" -> println("Task 2 - Make a reservation (not implemented yet)")
                "3" -> println("Task 3 - View and cancel reservations (not implemented yet)")
                "0" -> running = false
                else -> println("Invalid option. Please choose 1, 2, 3 or 0.")
            }
        }

        println("Goodbye!")
    }
}
