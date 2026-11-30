# Campus Community Management System - Member A (`memberA`)

QHO543 Object Oriented Design and Development - AE1 Group Project (console mode, Kotlin).

This branch is **Member A's individual work before integration**: the student functionality (Tasks 1-3).
It runs on its own with the compulsory seeded data and does not depend on the Member B branch.

## How to run

1. Open this folder in IntelliJ IDEA (**File > Open**). The project uses the JDK `openjdk-27` and the
   `KotlinJavaRuntime` library (IntelliJ downloads it the first time the project is opened).
2. **Build > Rebuild Project**.
3. Open `src/main/kotlin/Main.kt` and click the green run button next to `fun main()`.
4. Use the menu in the Run console (type the option and press Enter).

```
===== CAMPUS COMMUNITY - STUDENT MENU =====
1. View and search community events   (Task 1)
2. Make an event reservation          (Task 2)
3. View and cancel my reservations    (Task 3)
0. Exit
```

## Classes

| Class | Purpose |
| --- | --- |
| `Main.kt` | `main()` creates the `DataStore` and starts the student menu |
| `StudentMenu` | Console menu - the only class that reads from the keyboard |
| `StudentEventService` | Task 1: list events, search by title / category / organiser / date, event details, `Full` status |
| `StudentReservationService` | Tasks 2 and 3: reservation checks, unique Reservation ID, confirmation, view and cancel reservations |
| `ReservationService` | Counts `Active` + `Completed` reservations and calculates the remaining capacity |
| `DataStore` | In-memory lists with the seeded data (6 students, 1 admin, 6 events, 14 reservations) |
| `Student`, `CommunityEvent`, `Reservation`, `Administrator`, `CampusCommunitySystem` | Agreed group template classes (attributes only) |

`DataStore` and `ReservationService` are **shared with the `memberB` branch**: they were written by Agata on
`memberB` and are used here unchanged, so both branches merge without conflicts.

## Rules implemented

- **Statuses** - events: `Upcoming`, `Full`, `Completed`, `Cancelled`; reservations: `Active`, `Completed`,
  `User Cancelled`, `Event Cancelled`. `Full` is calculated (an `Upcoming` event with 0 places left); the stored
  status is not changed.
- **Make a reservation** - the student must exist, the event must be `Upcoming`, it must have places left and the
  student must not already have an `Active` or `Completed` reservation for it. New IDs continue from the highest
  one (R015, R016, ...).
- **Cancel a reservation** - only the student's own `Active` reservations for `Upcoming` events. The reservation
  is kept with the status `User Cancelled` and the place goes back to the event.
- Nothing is hard-coded except the initial seeded data: counts and remaining capacity are always calculated.

## Quick test with the seeded data

| Try | Expected result |
| --- | --- |
| 1 > 1 (view all) | 6 events, E002 `Full`, E004/E005 `Completed`, E006 `Cancelled` |
| 1 > 2 `python`, 3 `sports`, 4 `rachel`, 5 `Oct` | E001, E002, E003, all events |
| Details of `E001` | 2 reservations, 4 remaining |
| 2 > `S003` > `E003` | Confirmation with Reservation ID R015, 4 places left |
| 2 > `S999` / `E002` / `E006` / `S001`+`E001` | Rejected: unknown student / full / cancelled / already reserved |
| 3 > `S001` > `y` > `R001` | R001 becomes `User Cancelled`, E001 has 5 places left |
| 3 > `S001` > `y` > `R009`, 3 > `S002` > `y` > `R013` | Refused: Completed / Event Cancelled |
