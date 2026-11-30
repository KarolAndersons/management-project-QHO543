// Console menu for Member A (student functionality, Tasks 1-3).
// This is the only class that reads from the keyboard - the logic is in the service classes.
class StudentMenu(private val dataStore: DataStore) {

    private val eventService = StudentEventService(dataStore)
    private val reservationService = StudentReservationService(dataStore, eventService)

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
                "2" -> makeReservation()
                "3" -> viewAndCancelReservations()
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
                "1" -> showEventsAndSelect(eventService.getAllEvents())
                "2" -> showEventsAndSelect(eventService.searchByTitle(readSearchText("title")))
                "3" -> showEventsAndSelect(eventService.searchByCategory(readSearchText("category")))
                "4" -> showEventsAndSelect(eventService.searchByOrganiser(readSearchText("organiser")))
                "5" -> showEventsAndSelect(eventService.searchByDate(readSearchText("date")))
                "0" -> back = true
                else -> println("Invalid option.")
            }
        }
    }

    // Shows a list of events and lets the student select one to see all its details
    private fun showEventsAndSelect(events: List<CommunityEvent>) {
        eventService.displayEventList(events)
        if (events.isEmpty()) {
            return
        }

        print("Enter an Event ID to see the details (or press Enter to go back): ")
        val eventId = readln().trim()
        if (eventId.isEmpty()) {
            return
        }

        val event = eventService.findEventById(eventId)
        if (event == null) {
            println("No event found with ID $eventId.")
        } else {
            eventService.displayEventDetails(event)
        }
    }

    // ---------- Task 2: make an event reservation ----------
    private fun makeReservation() {
        println()
        println("===== MAKE AN EVENT RESERVATION =====")
        print("Enter your Student ID (e.g. S001): ")
        val studentId = readln().trim()

        val student = reservationService.findStudentById(studentId)
        if (student == null) {
            println("Student ID $studentId was not found.")
            return
        }

        println("Student: ${student.name} (${student.studentId})")

        // Show the events so the student can choose one
        eventService.displayEventList(eventService.getAllEvents())
        print("Enter the Event ID you want to reserve: ")
        val eventId = readln().trim()

        val reservation = reservationService.makeReservation(student.studentId, eventId)
        if (reservation != null) {
            reservationService.printConfirmation(reservation)

            // Show that the remaining capacity was updated
            val event = eventService.findEventById(reservation.eventId)
            if (event != null) {
                println("Places left for ${event.title}: ${eventService.getRemainingCapacity(event)}")
            }
        }
    }

    // ---------- Task 3: view and cancel my reservations ----------
    private fun viewAndCancelReservations() {
        println()
        println("===== MY RESERVATIONS =====")
        print("Enter your Student ID (e.g. S001): ")
        val studentId = readln().trim()

        val student = reservationService.findStudentById(studentId)
        if (student == null) {
            println("Student ID $studentId was not found.")
            return
        }

        reservationService.displayStudentReservations(student)
        if (reservationService.getReservationsForStudent(student.studentId).isEmpty()) {
            return
        }

        print("Do you want to cancel a reservation? (y/n): ")
        val answer = readln().trim()
        if (!answer.equals("y", ignoreCase = true)) {
            return
        }

        print("Enter the Reservation ID to cancel: ")
        val reservationId = readln().trim()
        if (reservationService.cancelReservation(student.studentId, reservationId)) {
            // show the list again so the student can see the new status
            reservationService.displayStudentReservations(student)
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
