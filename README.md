# Car Parking Management System - Java 21 Application

A comprehensive car parking management system demonstrating advanced Java features from Java 21 LTS.

## Features Demonstrated

### Fundamentals
- **Classes**: Object-oriented design with proper encapsulation
- **this() and this.**: Constructor chaining and member access
- **Method Overloading**: Multiple constructors with different parameters
- **Varargs**: Variable-length argument methods
- **LVTI (Local Variable Type Inference)**: Using `var` keyword
- **Encapsulation**: Private fields with public getters/setters
- **Interfaces**: Abstract contracts for behavior
- **Inheritance**: Vehicle class hierarchy with method overriding
- **Polymorphism**: Dynamic method dispatch
- **super() and super.**: Parent class constructor and member access
- **Exceptions**: Both checked (SQLException) and unchecked (IllegalArgumentException) exceptions
- **Enums**: VehicleType, SpotType, and SessionStatus enums with methods
- **Arrays**: Fixed-size collections
- **Java Core API**:
  - String manipulation
  - StringBuilder for efficient string building
  - ArrayList for dynamic collections
  - Date API (LocalDateTime) for time management

### Advanced Features
- **Call-by-value and Defensive Copying**: Demonstrated in parking operations
- **Interface Methods**: Default, static, and private interface methods (if needed)
- **Records**: Immutable ParkingSession data class
- **Custom Immutable Type**: ParkingFee with factory methods
- **Lambdas and Predicates**: Filtering and stream operations
- **Effectively Final Variables**: Variables used in lambda expressions
- **Method References**: Vehicle::getLicensePlate
- **Switch Expressions**: Modern switch with arrow syntax
- **Pattern Matching**: instanceof with pattern variables and switch pattern matching
- **Sealed Classes**: Vehicle hierarchy restricts subclasses

## Project Structure

```
src/main/java/com/carparking/
├── CarParkingApplication.java       # Main application entry point
├── enums/                           # Enum types
│   ├── SessionStatus.java
│   ├── SpotType.java
│   └── VehicleType.java
├── model/                           # Domain models
│   ├── Car.java
│   ├── Motorcycle.java
│   ├── Truck.java
│   ├── Van.java
│   ├── Vehicle.java                 # Sealed abstract class
│   ├── ParkingSpot.java
│   ├── ParkingSession.java          # Record
│   └── ParkingFee.java              # Immutable type
├── repository/                      # Data access layer
│   ├── DatabaseConnection.java
│   ├── VehicleRepository.java
│   ├── ParkingSpotRepository.java
│   └── ParkingSessionRepository.java
├── service/                         # Business logic
│   └── ParkingService.java
└── util/                            # Utility classes
    └── DisplayHelper.java
```

## Database Schema

The application uses Supabase PostgreSQL database with the following tables:

- **vehicles**: Stores vehicle information
- **parking_spots**: Manages parking spot inventory
- **parking_sessions**: Tracks parking sessions and fees

## Prerequisites

- Java 21 or higher
- Maven 3.6+
- Supabase account (database connection configured via .env file)

## Setup

1. Ensure your `.env` file contains:
   ```
   VITE_SUPABASE_URL=your_supabase_url
   VITE_SUPABASE_ANON_KEY=your_anon_key
   ```

2. The database schema is automatically created via Supabase migrations.

## Building and Running

### Using Maven

```bash
# Clean and compile
mvn clean compile

# Run the application
mvn exec:java -Dexec.mainClass="com.carparking.CarParkingApplication"

# Or build and run
mvn clean package
java -jar target/car-parking-system-1.0-SNAPSHOT.jar
```

### Manual Compilation

```bash
# Compile all Java files
javac -d target/classes \
  --enable-preview \
  -cp ".:path/to/postgresql.jar" \
  src/main/java/com/carparking/**/*.java

# Run the application
java -cp "target/classes:path/to/postgresql.jar" \
  --enable-preview \
  com.carparking.CarParkingApplication
```

## Application Flow

The application demonstrates:

1. **Fundamentals**: Creating vehicles, parking spots, and basic operations
2. **Advanced Features**: Records, sealed classes, immutable types
3. **Parking Operations**: Vehicle registration, parking, and exit
4. **Lambdas & Predicates**: Filtering and functional programming
5. **Switch Expressions**: Pattern matching and modern switch syntax

## Key Java Features by Component

### Sealed Classes (Vehicle.java)
```java
public abstract sealed class Vehicle permits Car, Motorcycle, Truck, Van {
    // Only these 4 classes can extend Vehicle
}
```

### Records (ParkingSession.java)
```java
public record ParkingSession(
    Long id,
    Long vehicleId,
    Long spotId,
    LocalDateTime entryTime,
    // ... other fields
) {
    // Immutable with compact constructor validation
}
```

### Immutable Types (ParkingFee.java)
```java
public final class ParkingFee {
    private final BigDecimal baseRate;
    private final BigDecimal hourlyRate;
    // Factory methods, no setters
}
```

### Lambdas and Predicates (ParkingService.java)
```java
Predicate<ParkingSpot> isNotOccupied = spot -> !spot.isOccupied();
Predicate<ParkingSpot> canAccommodateVehicle = spot -> vehicle.canParkIn(spot.getSpotType());
```

### Switch Expressions
```java
var description = switch (type) {
    case COMPACT -> "Small vehicles only";
    case STANDARD -> "Regular sized vehicles";
    case LARGE -> "Trucks, vans, and large vehicles";
    case HANDICAPPED -> "Reserved for disabled persons";
};
```

### Pattern Matching
```java
if (vehicle instanceof Car car) {
    System.out.println(car.getNumberOfDoors());
}
```

## Notes

- Java 21 features are used extensively throughout the application
- The application demonstrates both theoretical concepts and practical implementation
- Database operations use JDBC with proper exception handling
- All Java core APIs (String, StringBuilder, List, Date API) are demonstrated
- The code follows Java naming conventions and best practices
