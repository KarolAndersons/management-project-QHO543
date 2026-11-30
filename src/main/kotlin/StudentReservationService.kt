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
}
