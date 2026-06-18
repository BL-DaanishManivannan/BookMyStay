# BookMyStay App

## Overview

BookMyStay is a hotel booking application that allows guests to search and reserve rooms and services on a first-come, first-served basis.

The system:

* Manages live room inventory
* Tracks room availability
* Processes bookings
* Prevents double-booking
* Supports add-on services
* Maintains booking history

This project is designed to teach Core Java and Data Structures through incremental use cases.

---

# Use Case 1: Room Inventory Setup & Management

## Data Structures

```java
HashMap<String, Integer> roomInventory;
HashMap<String, Double> roomPrices;
```

### Purpose

* Room Type → Available Count
* Room Type → Price Per Night

## Concepts

* Fast lookup
* Centralized inventory
* Data consistency

## Requirements

* Initialize room types:

  * Single
  * Double
  * Suite
* Store room counts
* Store room prices
* Support inventory updates
* Display room availability

## Goal

Maintain a single source of truth for room inventory.

## Actors

* Hotel Admin
* Inventory Service

## Flow

```text
Add Room Type
→ Store in HashMap
→ Update Count/Price
→ Confirm
```

## Benefits

* O(1) inventory access
* Clean room management
* Easy scalability

## Previous Limitation

```text
Manual registers
→ inconsistent counts
→ overbooking
```

---

# Use Case 2: Room Search & Availability Check

## Data Structures

```java
HashMap<String, Integer>
HashMap<String, Double>
```

## Concepts

* Read-only access
* Defensive checks
* Availability validation

## Requirements

* Display available room types
* Show pricing
* Show amenities
* Prevent booking unavailable rooms

## Goal

Allow guests to search rooms without altering inventory.

## Actors

* Guest
* Search Service

## Flow

```text
Search Request
→ HashMap Lookup
→ Filter Available Rooms
→ Display Results
```

## Benefits

* No mutation during search
* Accurate availability
* Fast response time

## Previous Limitation

```text
Static listings
→ outdated availability
```

---

# Use Case 3: Booking Request (First-Come-First-Served)

## Data Structures

```java
Queue<Reservation> bookingQueue = new LinkedList<>();
```

## Concepts

* FIFO processing
* Fair allocation
* Request ordering

## Requirements

* Accept booking requests
* Enforce arrival order
* Handle high traffic scenarios

## Goal

Ensure booking fairness during peak demand.

## Actors

* Guest
* Booking Queue Service

## Flow

```text
Booking Request
→ Enqueue
→ Await Processing
```

## Benefits

* Predictable booking order
* No request-level race conditions
* Real-world fairness model

## Previous Limitation

```text
Parallel requests
→ inconsistent allocations
```

---

# Use Case 4: Reservation Confirmation & Room Allocation

## Data Structures

```java
Set<String> bookedRoomIds = new HashSet<>();

HashMap<String, Set<String>> allocatedRooms;
```

### Purpose

* Track booked room IDs
* Room Type → Assigned Rooms

## Concepts

* Uniqueness enforcement
* Duplicate prevention
* Atomic allocation

## Requirements

* Assign unique room IDs
* Prevent room reuse
* Update availability immediately

## Goal

Guarantee zero double-booking.

## Actors

* Booking Service
* Inventory Service

## Flow

```text
Dequeue Request
→ Assign Room ID
→ Add To Set
→ Decrement Inventory
```

## Benefits

* Strong booking integrity
* Instant inventory synchronization
* Conflict-free allocation

## Previous Limitation

```text
Room overlap
→ guest dissatisfaction
```

---

# Use Case 5: Add-On Service Selection

## Data Structures

```java
Map<String, List<Service>> reservationServices;
```

### Purpose

```text
Reservation ID → Services
```

## Concepts

* One-to-many mapping
* Composition
* Extensible service model

## Requirements

* Attach services:

  * Breakfast
  * Spa
  * Airport Pickup
* Allow multiple services per booking
* Calculate additional cost

## Goal

Enhance bookings with optional services.

## Actors

* Guest
* Service Management Module

## Flow

```text
Select Service
→ Add To List
→ Map To Reservation ID
```

## Benefits

* Flexible service attachment
* Clean reservation-service mapping
* Easy future expansion

## Previous Limitation

```text
Manual add-ons
→ billing errors
```

---

# Use Case 6: Booking History & Reporting

## Data Structures

```java
List<Reservation> bookingHistory;
```

## Concepts

* Ordered data storage
* Historical tracking
* Audit support

## Requirements

* Store confirmed reservations
* Support cancellation
* Support review/history lookup
* Generate reports

## Goal

Maintain complete booking history.

## Actors

* Admin
* Reporting Service

## Flow

```text
Confirm Booking
→ Add To List
→ Persist
→ Retrieve When Needed
```

## Benefits

* Reliable audit trail
* Simplified reporting
* Improved customer support

---

# Recommended UC Breakdown for BridgeLabz

## UC0

Project Setup

* Package structure
* Main class
* Welcome message

Commit:

```text
UC0: Setup BookMyStay project structure
```

## UC1

Room Inventory Management

Commit:

```text
UC1: Implement room inventory setup and management
```

## UC2

Room Search and Availability Check

Commit:

```text
UC2: Implement room search and availability checking
```

## UC3

Booking Request Queue

Commit:

```text
UC3: Implement first-come-first-served booking queue
```

## UC4

Reservation Confirmation and Room Allocation

Commit:

```text
UC4: Implement reservation confirmation and room allocation
```

## UC5

Add-On Service Management

Commit:

```text
UC5: Implement add-on service selection and pricing
```

## UC6

Booking History and Reporting

Commit:

```text
UC6: Implement booking history and reporting
```

## Final Commit

```text
Final: Complete BookMyStay hotel booking system
```
