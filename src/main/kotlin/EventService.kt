import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.time.format.ResolverStyle
import java.util.Locale

class EventService(val dataStore: DataStore) {

    val reservationService = ReservationService(dataStore)

    fun displayEvent(event: CommunityEvent) {
        println("Event ID: ${event.eventId}")
        println("Title: ${event.title}")
        println("Category: ${event.category}")
        println("Organiser: ${event.organiser}")
        println("Date: ${event.date}")
        println("Time: ${event.time}")
        println("Location: ${event.location}")
        println("Maximum capacity: ${event.maxCapacity}")
        println("Number of reservations: ${reservationService.countReservations(event.eventId)}")
        println("Remaining capacity: ${reservationService.remainingCapacity(event.eventId)}")

        // Display Full when an upcoming event has no remaining capacity
        if (event.status == "Upcoming" &&
            reservationService.remainingCapacity(event.eventId) == 0
        ) {
            println("Status: Full")
        } else {
            println("Status: ${event.status}")
        }

        println("--------------------------------")
    }

    fun displayAllEvents() {
        println("===== ALL COMMUNITY EVENTS =====")

        for (event in dataStore.events) {
            displayEvent(event)
        }
    }

    fun displayUpcomingEvents() {
        println("===== UPCOMING EVENTS =====")

        for (event in dataStore.events) {
            if (event.status == "Upcoming") {
                displayEvent(event)
            }
        }
    }

    fun displayCompletedEvents() {
        println("===== COMPLETED EVENTS =====")

        for (event in dataStore.events) {
            if (event.status == "Completed") {
                displayEvent(event)
            }
        }
    }

    fun displayCancelledEvents() {
        println("===== CANCELLED EVENTS =====")

        for (event in dataStore.events) {
            if (event.status == "Cancelled") {
                displayEvent(event)
            }
        }
    }

    fun generateEventId(): String {
        val highestId = dataStore.events.maxOfOrNull {
            it.eventId.removePrefix("E").toInt()
        } ?: 0

        return "E" + (highestId + 1).toString().padStart(3, '0')
    }

    fun isValidDate(date: String): Boolean {
        val formatter = DateTimeFormatter
            .ofPattern("dd MMM uuuu", Locale.ENGLISH)
            .withResolverStyle(ResolverStyle.STRICT)

        return try {
            val parsedDate = LocalDate.parse(date, formatter)
            parsedDate.format(formatter) == date
        } catch (e: java.time.format.DateTimeParseException) {
            false
        }
    }

    fun isValidTime(time: String): Boolean {
        val formatter = DateTimeFormatter
            .ofPattern("HH:mm")
            .withResolverStyle(ResolverStyle.STRICT)

        return try {
            val parsedTime = LocalTime.parse(time, formatter)
            parsedTime.format(formatter) == time
        } catch (e: java.time.format.DateTimeParseException) {
            false
        }
    }

    fun addEvent() {
        println("===== ADD NEW EVENT =====")

        print("Enter title: ")
        val title = readln().trim()

        print("Enter category: ")
        val category = readln().trim()

        print("Enter organiser: ")
        val organiser = readln().trim()

        print("Enter date (dd MMM yyyy): ")
        val date = readln().trim()

        print("Enter time (HH:mm): ")
        val time = readln().trim()

        print("Enter location: ")
        val location = readln().trim()

        print("Enter maximum capacity: ")
        val capacityInput = readln().trim()

        // Validate empty fields
        if (title.isBlank() || category.isBlank() ||
            organiser.isBlank() || date.isBlank() ||
            time.isBlank() || location.isBlank() ||
            capacityInput.isBlank()
        ) {
            println("Error: All fields must be completed.")
            return
        }

        // Validate capacity
        val maxCapacity = capacityInput.toIntOrNull()

        if (maxCapacity == null || maxCapacity <= 0) {
            println("Error: Capacity must be a positive integer.")
            return
        }

        // Validate date
        if (!isValidDate(date)) {
            println("Error: Invalid date format. Use dd MMM yyyy.")
            return
        }

        // Validate time
        if (!isValidTime(time)) {
            println("Error: Invalid time format. Use HH:mm.")
            return
        }

        // Generate a unique event ID
        val eventId = generateEventId()

        // Create the new event
        val newEvent = CommunityEvent(
            eventId,
            title,
            category,
            organiser,
            date,
            time,
            location,
            maxCapacity,
            "Upcoming"
        )

        // Add the event to the data store
        dataStore.events.add(newEvent)

        println("Event added successfully.")
        println("New Event ID: $eventId")
    }

    fun editEvent() {
        println("===== EDIT EVENT =====")

        print("Enter Event ID: ")
        val eventId = readln().trim()

        val event = dataStore.events.find {
            it.eventId == eventId
        }

        if (event == null) {
            println("Error: Event not found.")
            return
        }

        println("Event found:")
        displayEvent(event)

        print("Enter new title: ")
        val title = readln().trim()

        print("Enter new category: ")
        val category = readln().trim()

        print("Enter new organiser: ")
        val organiser = readln().trim()

        print("Enter new date (dd MMM yyyy): ")
        val date = readln().trim()

        print("Enter new time (HH:mm): ")
        val time = readln().trim()

        print("Enter new location: ")
        val location = readln().trim()

        print("Enter new maximum capacity: ")
        val capacityInput = readln().trim()

        // Validate empty fields
        if (title.isBlank() || category.isBlank() ||
            organiser.isBlank() || date.isBlank() ||
            time.isBlank() || location.isBlank() ||
            capacityInput.isBlank()
        ) {
            println("Error: All fields must be completed.")
            return
        }

        // Validate capacity
        val maxCapacity = capacityInput.toIntOrNull()

        if (maxCapacity == null || maxCapacity <= 0) {
            println("Error: Capacity must be a positive integer.")
            return
        }

        // Validate date
        if (!isValidDate(date)) {
            println("Error: Invalid date format. Use dd MMM yyyy.")
            return
        }

        // Validate time
        if (!isValidTime(time)) {
            println("Error: Invalid time format. Use HH:mm.")
            return
        }

        // Validate capacity against existing reservations
        val reservationCount = reservationService.countReservations(eventId)

        if (maxCapacity < reservationCount) {
            println("Error: Capacity cannot be lower than the number of existing reservations.")
            return
        }

        // Update event details
        event.title = title
        event.category = category
        event.organiser = organiser
        event.date = date
        event.time = time
        event.location = location
        event.maxCapacity = maxCapacity

        println("Event updated successfully.")
    }

    fun cancelEvent() {
        println("===== CANCEL EVENT =====")

        print("Enter Event ID: ")
        val eventId = readln().trim()

        val event = dataStore.events.find {
            it.eventId == eventId
        }

        // Check if the event exists
        if (event == null) {
            println("Error: Event not found.")
            return
        }

        // Check if the event can be cancelled
        if (event.status != "Upcoming") {
            println("Error: Only upcoming events can be cancelled.")
            return
        }

        // Change the event status to Cancelled
        event.status = "Cancelled"

        // Cancel all active reservations for this event
        for (reservation in dataStore.reservations) {
            if (reservation.eventId == eventId &&
                reservation.status == "Active"
            ) {
                reservation.status = "Event Cancelled"
            }
        }

        println("Event cancelled successfully.")
    }
}