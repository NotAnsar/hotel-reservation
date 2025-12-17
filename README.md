# 🏨 Hotel Reservation System

A hotel booking system that manages rooms, users, and reservations with date-based availability checking.

## ✨ Features

- ✅ Create and manage hotel rooms (STANDARD, JUNIOR, SUITE)
- ✅ Create users with balance management
- ✅ Book rooms for specific date ranges
- ✅ Prevent double bookings with overlap detection
- ✅ Automatic cost calculation based on nights
- ✅ Balance deduction after successful booking
- ✅ Print all bookings (newest first)
- ✅ Full unit test coverage (19 tests)

## 🏗️ Project Structure

```
src/
├── main/java/com/hotel/
│   ├── Main.java                    # Demo application
│   ├── entities/
│   │   ├── Booking.java             # Booking entity
│   │   ├── Room.java                # Room entity
│   │   └── User.java                # User entity
│   ├── enums/
│   │   └── RoomType.java            # STANDARD, JUNIOR, SUITE
│   └── service/
│       └── Service.java             # Core business logic
└── test/java/com/hotel/service/
    └── ServiceTest.java             # Unit tests (19 tests)
```

## 🚀 How to Run

### Prerequisites

- Java 17 or higher
- Maven 3.6+

### Run the Application

```bash
mvn compile exec:java -Dexec.mainClass="com.hotel.Main"
```

### Run Tests

```bash
mvn test
```

## 📋 Example Output

```
Booking failed: Insufficient balance
Booking failed: Check-in date cannot be after check-out date
Booking successful: Booking{id=2, user=User{id=1, balance=4000}, room=Room{number=1, ...}, checkIn=2026-07-07, checkOut=2026-07-08, nights=1}
Booking failed: Room not available
Booking successful: Booking{id=4, user=User{id=2, balance=7000}, room=Room{number=3, ...}, checkIn=2026-07-07, checkOut=2026-07-08, nights=1}

Rooms:
Room{number=3, pricePerNight=3000, roomType=SUITE}
Room{number=2, pricePerNight=2000, roomType=JUNIOR}
Room{number=1, pricePerNight=10000, roomType=SUITE}

Users:
User{id=2, balance=7000}
User{id=1, balance=4000}

Bookings:
Booking{id=4, ...}
Booking{id=2, ...}
```

## 🧪 Test Coverage

| Category           | Tests        |
| ------------------ | ------------ |
| Room operations    | 4 tests      |
| User operations    | 4 tests      |
| Booking operations | 8 tests      |
| Multiple bookings  | 3 tests      |
| **Total**          | **19 tests** |

## 🛠️ Technical Decisions

1. **Modern Java Date API**: Uses `LocalDate` instead of deprecated `java.util.Date`
2. **Encapsulation**: All fields are private with controlled access via getters
3. **Immutable collections**: `getRooms()`, `getUsers()`, `getBookings()` return unmodifiable lists
4. **Overlap detection**: Proper date overlap algorithm for availability checking
5. **Fail-fast validation**: All inputs validated before processing

## 💡 Design Questions (Bonus)

### 1. Is putting all functions in the same service recommended?

**No**, putting all functions in one service class violates the **Single Responsibility Principle (SRP)**. As the system grows, this approach leads to:

- Harder maintenance and testing
- Tight coupling between unrelated functionality
- Difficulty adding new features

**Recommendation**: Separate into `RoomService`, `UserService`, and `BookingService` for better modularity and testability.

### 2. Room updates should not impact previous bookings - alternative approaches?

**Current approach**: `setRoom()` modifies the room directly, which could affect existing bookings' displayed information.

**Alternative approaches**:

1. **Snapshot pattern**: Store a copy of room details in each `Booking` at creation time
2. **Versioning**: Create a new room record instead of updating, linking bookings to specific versions
3. **Immutable rooms**: Make rooms immutable after creation; create new rooms for changes

**Recommendation**: Use the **snapshot pattern** - store `roomType`, `pricePerNight` directly in the `Booking` entity. This ensures:

- Historical accuracy for reports
- Booking integrity (price at time of booking is preserved)
- Simpler querying for billing/invoicing
