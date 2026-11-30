fun main() {
    val dataStore = DataStore()
    val eventService = EventService(dataStore)

    println("Events before adding: ${dataStore.events.size}")

    eventService.addEvent()

    println("Events after adding: ${dataStore.events.size}")

    eventService.displayAllEvents()
    eventService.displayUpcomingEvents()
}