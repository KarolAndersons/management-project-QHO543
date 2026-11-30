// Member A - individual branch (memberA)
// Runs the student functionality (Tasks 1-3) on its own, using only the seeded data.
fun main() {
    val dataStore = DataStore()
    val studentMenu = StudentMenu(dataStore)
    studentMenu.start()
}
