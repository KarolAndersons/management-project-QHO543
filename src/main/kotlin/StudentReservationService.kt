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
}
