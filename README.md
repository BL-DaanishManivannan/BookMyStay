# BookMyStay

A hotel booking application that lets guests search and reserve rooms/services on a first-come, first-served basis.

## Features

- Room inventory management (Single, Double, Suite)
- Real-time room search and availability checking
- First-come-first-served booking queue
- Reservation confirmation with unique room allocation
- Add-on services (Breakfast, Spa, Airport Pickup)
- Booking history and reporting

## Tech Stack

- **Language:** Java (Core Java)
- **Data Structures:** HashMap, LinkedList Queue, HashSet, ArrayList

## How to Run

```bash
# Compile
javac -d out src/com/bookmystay/main/BookMyStayApp.java

# Run
java -cp out com.bookmystay.main.BookMyStayApp
```

## Project Structure

```
src/
└── com/bookmystay/
    ├── main/       — Application entry point
    ├── model/      — Data models (Room, Reservation, Service)
    ├── service/    — Business logic services
    └── util/       — Utility helpers
```
