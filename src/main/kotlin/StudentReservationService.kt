// Tasks 2 and 3 - Make a reservation, print the confirmation, view and cancel reservations (Member A)
class StudentReservationService(
    private val dataStore: DataStore,
    private val eventService: StudentEventService
) {

    // Our group has two members, so there is no login: the student is identified by a predefined Student ID.
    // Returns null if the student does not exist ("s001" also works).
    fun findStudentById(studentId: String): Student? {
        return dataStore.students.find { student -> student.studentId.equals(studentId.trim(), ignoreCase = true) }
    }

    // Creates the next Reservation ID: the highest number used so far + 1 (R014 -> R015).
    // Same idea as generateEventId() on memberB. Reservations are never deleted,
    // so an ID is never used twice while the program is running.
    fun generateReservationId(): String {
        val highestNumber = dataStore.reservations.maxOfOrNull { reservation ->
            reservation.reservationId.removePrefix("R").toIntOrNull() ?: 0
        } ?: 0

        return "R" + (highestNumber + 1).toString().padStart(3, '0')
    }

    // Task 2: checks the reservation and, if everything is OK, creates it.
    // Returns the new reservation, or null if a check fails (the reason is printed).
    fun makeReservation(studentId: String, eventId: String): Reservation? {
        // 1. the student must exist
        val student = findStudentById(studentId)
        if (student == null) {
            println("Reservation failed: student $studentId does not exist.")
            return null
        }

        // 2. the event must exist and be available (only Upcoming events can be reserved)
        val event = eventService.findEventById(eventId)
        if (event == null) {
            println("Reservation failed: event $eventId does not exist.")
            return null
        }
        if (event.status != "Upcoming") {
            println("Reservation failed: ${event.title} is ${event.status} and cannot be reserved.")
            return null
        }

        // 3. the event must have places left (calculated by ReservationService)
        if (eventService.getRemainingCapacity(event) <= 0) {
            println("Reservation failed: ${event.title} is full (0 of ${event.maxCapacity} places left).")
            return null
        }

        // 4. the student cannot reserve the same event twice
        val existingReservation = findExistingReservation(student.studentId, event.eventId)
        if (existingReservation != null) {
            println("Reservation failed: you already have reservation ${existingReservation.reservationId} for ${event.title}.")
            return null
        }

        // Everything is OK: create the reservation as Active.
        // The remaining capacity goes down by itself because it is calculated from the reservations.
        val reservation = Reservation(generateReservationId(), student.studentId, event.eventId, "Active")
        dataStore.reservations.add(reservation)
        return reservation
    }

    // Looks for a reservation of this student for this event that still counts (Active or Completed).
    // A "User Cancelled" reservation does not count, so the student can book the event again.
    private fun findExistingReservation(studentId: String, eventId: String): Reservation? {
        return dataStore.reservations.find { reservation ->
            reservation.studentId == studentId && reservation.eventId == eventId &&
                    (reservation.status == "Active" || reservation.status == "Completed")
        }
    }

    // Prints the confirmation in the exact format from the brief
    fun printConfirmation(reservation: Reservation) {
        val student = findStudentById(reservation.studentId)
        val event = eventService.findEventById(reservation.eventId)
        if (student == null || event == null) {
            return
        }

        println()
        println("******************************")
        println("CAMPUS COMMUNITY")
        println("EVENT RESERVATION")
        println()
        println("Student: ${student.name}")
        println("Student ID: ${student.studentId}")
        println("Event: ${event.title}")
        println("Category: ${event.category}")
        println("Date: ${event.date}")
        println("Time: ${event.time}")
        println("Location: ${event.location}")
        println("Reservation ID: ${reservation.reservationId}")
        println("******************************")
    }

    // Task 3: all the reservations of one student (past, current and upcoming events)
    fun getReservationsForStudent(studentId: String): List<Reservation> {
        return dataStore.reservations.filter { reservation -> reservation.studentId == studentId }
    }

    // Prints the student's reservations as a table with the event status and the reservation status
    fun displayStudentReservations(student: Student) {
        val reservations = getReservationsForStudent(student.studentId)

        println()
        println("===== RESERVATIONS FOR ${student.name} (${student.studentId}) =====")
        if (reservations.isEmpty()) {
            println("You have no reservations.")
            return
        }

        println(
            "Res ID".padEnd(8) + "Event".padEnd(31) + "Date".padEnd(13) + "Time".padEnd(7) +
                    "Event status".padEnd(14) + "Reservation status"
        )
        println("-".repeat(91))

        for (reservation in reservations) {
            val event = eventService.findEventById(reservation.eventId)
            if (event == null) {
                println(reservation.reservationId.padEnd(8) + "Unknown event (${reservation.eventId})")
                continue
            }

            println(
                reservation.reservationId.padEnd(8) + event.title.padEnd(31) + event.date.padEnd(13) +
                        event.time.padEnd(7) + eventService.getDisplayStatus(event).padEnd(14) + reservation.status
            )
        }
    }

    // Task 3: cancels one of the student's reservations.
    // The reservation is NOT deleted - its status changes to "User Cancelled" so it stays in the history.
    // Returns true if it was cancelled.
    fun cancelReservation(studentId: String, reservationId: String): Boolean {
        // the reservation must exist and belong to this student
        val reservation = dataStore.reservations.find { reservation ->
            reservation.reservationId.equals(reservationId.trim(), ignoreCase = true) && reservation.studentId == studentId
        }
        if (reservation == null) {
            println("Cancellation failed: reservation $reservationId was not found in your reservations.")
            return false
        }

        // these reservations can't be cancelled by the student
        when (reservation.status) {
            "Completed" -> {
                println("Cancellation failed: reservation ${reservation.reservationId} is Completed (the event has already happened).")
                return false
            }
            "User Cancelled" -> {
                println("Cancellation failed: reservation ${reservation.reservationId} is already cancelled.")
                return false
            }
            "Event Cancelled" -> {
                println("Cancellation failed: the event of reservation ${reservation.reservationId} was cancelled by the administrator.")
                return false
            }
        }

        // only Active reservations for an Upcoming event can be cancelled
        val reservationEvent = eventService.findEventById(reservation.eventId)
        if (reservation.status != "Active" || reservationEvent == null || reservationEvent.status != "Upcoming") {
            println("Cancellation failed: only Active reservations for upcoming events can be cancelled.")
            return false
        }

        reservation.status = "User Cancelled"
        println("Reservation ${reservation.reservationId} for ${reservationEvent.title} has been cancelled.")

        // The place goes back to the event because User Cancelled reservations are not counted
        println("Places left for ${reservationEvent.title}: ${eventService.getRemainingCapacity(reservationEvent)}")
        return true
    }
}
