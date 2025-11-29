package com.carparking;

import com.carparking.enums.SpotType;
import com.carparking.model.*;
import com.carparking.service.ParkingService;
import com.carparking.util.DisplayHelper;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class CarParkingApplication {

    public static void main(String[] args) {
        DisplayHelper.printHeader("CAR PARKING MANAGEMENT SYSTEM ");

        var service = new ParkingService();

        try {
            demonstrateFundamentals(service);
            demonstrateAdvancedFeatures(service);
            demonstrateParkingOperations(service);
            demonstrateLambdasAndPredicates(service);
            demonstrateSwitchExpressions();

            DisplayHelper.printHeader("DEMONSTRATION COMPLETED SUCCESSFULLY");
            DisplayHelper.printSuccess("All Java features demonstrated successfully!");

        } catch (SQLException e) {
            DisplayHelper.printError("Database error: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            DisplayHelper.printError("Application error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void demonstrateFundamentals(ParkingService service) throws SQLException {
        DisplayHelper.printSubHeader("1. FUNDAMENTALS DEMONSTRATION");

        System.out.println("\n--- Classes, Encapsulation, and Inheritance ---");
        var car = new Car("ABC123", "John Doe", "555-0001", "Red", 4);
        var motorcycle = new Motorcycle("XYZ789", "Jane Smith", "555-0002", "Black", false);
        var truck = new Truck("TRK456", "Bob Johnson", "555-0003", "Blue", 5.0);
        var van = new Van("VAN789", "Alice Brown", "555-0004", "White", 12);

        System.out.println("Created vehicles:");
        System.out.println("  " + car.getDescription());
        System.out.println("  " + motorcycle.getDescription());
        System.out.println("  " + truck.getDescription());
        System.out.println("  " + van.getDescription());

        System.out.println("\n--- Method Overloading (Constructor Overloading) ---");
        var car2 = new Car("DEF456", "Mike Wilson", "555-0005", "Green");
        System.out.println("Car with default doors: " + car2.getDescription());

        var motorcycle2 = new Motorcycle("MTC999", "Sarah Davis", "555-0006", "Red", true);
        System.out.println("Motorcycle with sidecar: " + motorcycle2.getDescription());

        System.out.println("\n--- Registering Vehicles (demonstrates this() and this.) ---");
        service.registerVehicle(car);
        service.registerVehicle(motorcycle);
        service.registerVehicle(truck);
        service.registerVehicle(van);
        service.registerVehicle(car2);
        service.registerVehicle(motorcycle2);

        DisplayHelper.printSuccess("Registered 6 vehicles");

        System.out.println("\n--- Arrays and Varargs ---");
        demonstrateVarargs("Floor 1", "Floor 2", "Floor 3");
        int[] floorNumbers = {1, 2, 3, 4, 5};
        System.out.println("Array of floor numbers: " + java.util.Arrays.toString(floorNumbers));

        System.out.println("\n--- LVTI (Local Variable Type Inference) ---");
        var spotCount = 10;
        var spotPrefix = "P";
        var floorLevel = 1;
        System.out.println("Using var for type inference: spotCount=" + spotCount +
                ", spotPrefix=" + spotPrefix + ", floorLevel=" + floorLevel);

        System.out.println("\n--- Creating Parking Spots ---");
        service.createMultipleParkingSpots(SpotType.COMPACT, 5, 1, "P1");
        service.createMultipleParkingSpots(SpotType.STANDARD, 5, 1, "P1");
        service.createMultipleParkingSpots(SpotType.LARGE, 3, 1, "P1");
        service.createMultipleParkingSpots(SpotType.HANDICAPPED, 2, 1, "P1");
        DisplayHelper.printSuccess("Created 15 parking spots on floor 1");

        System.out.println("\n--- Enums ---");
        for (SpotType type : SpotType.values()) {
            System.out.println("  " + type.toString());
        }

        System.out.println("\n--- Java Core API: String and StringBuilder ---");
        var licensePlate = car.getLicensePlate();
        var upperPlate = licensePlate.toUpperCase();
        var containsABC = licensePlate.contains("ABC");
        System.out.println("License plate: " + licensePlate);
        System.out.println("Upper case: " + upperPlate);
        System.out.println("Contains 'ABC': " + containsABC);

        var sb = new StringBuilder();
        sb.append("Vehicle: ").append(car.getLicensePlate())
          .append(" - Owner: ").append(car.getOwnerName());
        System.out.println("StringBuilder result: " + sb.toString());

        System.out.println("\n--- Java Core API: ArrayList ---");
        List<String> vehicleTypes = new ArrayList<>();
        vehicleTypes.add("Car");
        vehicleTypes.add("Motorcycle");
        vehicleTypes.add("Truck");
        vehicleTypes.add("Van");
        System.out.println("Vehicle types: " + vehicleTypes);
        System.out.println("First type: " + vehicleTypes.get(0));
        System.out.println("Size: " + vehicleTypes.size());
    }

    private static void demonstrateVarargs(String... floors) {
        System.out.print("Varargs demonstration - Floors: ");
        for (String floor : floors) {
            System.out.print(floor + " ");
        }
        System.out.println();
    }

    private static void demonstrateAdvancedFeatures(ParkingService service) throws SQLException {
        DisplayHelper.printSubHeader("2. ADVANCED FEATURES DEMONSTRATION");

        System.out.println("\n--- Records (Immutable Data Classes) ---");
        var session = new ParkingSession(1L, 1L);
        System.out.println("Created parking session (record): " + session);
        System.out.println("Session vehicle ID: " + session.vehicleId());
        System.out.println("Session is active: " + session.isActive());

        var sessionWithExit = session.withExitTime(java.time.LocalDateTime.now());
        System.out.println("Updated session with exit time (new instance): " + sessionWithExit);
        System.out.println("Original session unchanged: " + session);

        System.out.println("\n--- Custom Immutable Type (ParkingFee) ---");
        var fee = ParkingFee.standard();
        System.out.println("Standard parking fee: " + fee);
        System.out.println("Fee for 120 minutes: $" + fee.calculateFee(120));

        var customFee = ParkingFee.of(
                new java.math.BigDecimal("5.00"),
                new java.math.BigDecimal("3.00")
        );
        System.out.println("Custom parking fee: " + customFee);

        System.out.println("\n--- Sealed Classes (Vehicle Hierarchy) ---");
        var vehicles = service.getAllVehicles();
        System.out.println("Vehicle sealed hierarchy permits: Car, Motorcycle, Truck, Van");
        vehicles.forEach(v -> {
            System.out.println("  " + v.getClass().getSimpleName() + ": " + v.getDescription());
        });

        // System.out.println("\n--- Exceptions (Checked and Unchecked) ---");
        // try {
        //     service.parkVehicle("NONEXISTENT");
        // } catch (SQLException e) {
        //     System.out.println("Caught checked SQLException: " + e.getMessage());
        // }

        try {
            ParkingFee.of(new java.math.BigDecimal("-1.00"), new java.math.BigDecimal("2.00"));
        } catch (IllegalArgumentException e) {
            System.out.println("Caught unchecked IllegalArgumentException: " + e.getMessage());
        }

        System.out.println("\n--- Call-by-value and Defensive Copying ---");
        var originalSpot = new ParkingSpot("DEMO-001", SpotType.STANDARD, 1);
        demonstrateCallByValue(originalSpot);
        System.out.println("Original spot after method call: " + originalSpot);

        System.out.println("\n--- Polymorphism and Method Overriding ---");
        List<Vehicle> allVehicles = service.getAllVehicles();
        for (var v : allVehicles) {
            System.out.println(v.getDescription() + " can park in LARGE spot: " +
                    v.canParkIn(SpotType.LARGE));
        }
    }

    private static void demonstrateCallByValue(ParkingSpot spot) {
        System.out.println("Inside method - original spot: " + spot.getSpotNumber());
        spot.setOccupied(true);
        System.out.println("Modified spot occupation status to: " + spot.isOccupied());
    }

    private static void demonstrateParkingOperations(ParkingService service) throws SQLException {
        DisplayHelper.printSubHeader("3. PARKING OPERATIONS");

        System.out.println("\n--- All Registered Vehicles ---");
        var allVehicles = service.getAllVehicles();
        DisplayHelper.printVehicles(allVehicles);

        System.out.println("\n--- All Parking Spots ---");
        var allSpots = service.getAllParkingSpots();
        DisplayHelper.printParkingSpots(allSpots);

        System.out.println("\n--- Parking Vehicles ---");
        service.parkVehicle("ABC123");
        DisplayHelper.printSuccess("Parked vehicle ABC123");

        service.parkVehicle("XYZ789");
        DisplayHelper.printSuccess("Parked vehicle XYZ789");

        service.parkVehicle("TRK456");
        DisplayHelper.printSuccess("Parked vehicle TRK456");

        System.out.println("\n--- Active Parking Sessions ---");
        var activeSessions = service.getActiveSessions();
        DisplayHelper.printSessions(activeSessions);

        System.out.println("\n--- Available Spots After Parking ---");
        var availableSpots = service.getAvailableSpots();
        System.out.println("Number of available spots: " + availableSpots.size());

        try {

    Thread.sleep(1000);  
} catch (InterruptedException e) {

    Thread.currentThread().interrupt();  
    System.err.println("Thread was interrupted: " + e.getMessage());
}


        System.out.println("\n--- Exiting Vehicle ---");
        var fee = service.exitVehicle("ABC123");
        DisplayHelper.printSuccess("Vehicle ABC123 exited");
        DisplayHelper.printFee(fee);

        System.out.println("\n--- All Sessions (Active and Completed) ---");
        var allSessions = service.getAllSessions();
        DisplayHelper.printSessions(allSessions);
    }

    private static void demonstrateLambdasAndPredicates(ParkingService service) throws SQLException {
        DisplayHelper.printSubHeader("4. LAMBDAS, PREDICATES, AND FUNCTIONAL INTERFACES");

        System.out.println("\n--- Lambda with Predicate ---");
        final var targetLicense = "XYZ789";
        Predicate<Vehicle> isTargetVehicle = v -> v.getLicensePlate().equals(targetLicense);

        var vehicles = service.getAllVehicles();
        var foundVehicle = vehicles.stream()
                .filter(isTargetVehicle)
                .findFirst();

        foundVehicle.ifPresent(v ->
                System.out.println("Found vehicle: " + v.getDescription())
        );

        System.out.println("\n--- Effectively Final Variables in Lambdas ---");
        var minFloor = 1;
        var spots = service.getAllParkingSpots();
        var spotsOnFloor = spots.stream()
                .filter(s -> s.getFloorNumber() >= minFloor)
                .toList();
        System.out.println("Spots on floor " + minFloor + " or above: " + spotsOnFloor.size());

        System.out.println("\n--- Method References ---");
        var licensePlates = vehicles.stream()
                .map(Vehicle::getLicensePlate)
                .toList();
        System.out.println("License plates (using method reference): " + licensePlates);

        var ownerNames = vehicles.stream()
                .map(Vehicle::getOwnerName)
                .distinct()
                .toList();
        System.out.println("Unique owner names: " + ownerNames);

        System.out.println("\n--- Predicate Composition (and, or, negate) ---");
        Predicate<ParkingSpot> isCompact = s -> s.getSpotType() == SpotType.COMPACT;
        Predicate<ParkingSpot> isAvailable = s -> !s.isOccupied();

        var availableCompactSpots = spots.stream()
                .filter(isCompact.and(isAvailable))
                .toList();
        System.out.println("Available compact spots: " + availableCompactSpots.size());

        var occupiedOrLarge = spots.stream()
                .filter(isAvailable.negate().or(s -> s.getSpotType() == SpotType.LARGE))
                .toList();
        System.out.println("Occupied or large spots: " + occupiedOrLarge.size());
    }

    private static void demonstrateSwitchExpressions() {
        DisplayHelper.printSubHeader("5. SWITCH EXPRESSIONS AND PATTERN MATCHING");

        System.out.println("\n--- Switch Expressions ---");
        var spotTypes = SpotType.values();
        for (var type : spotTypes) {
            var description = switch (type) {
                case COMPACT -> "Small vehicles only";
                case STANDARD -> "Regular sized vehicles";
                case LARGE -> "Trucks, vans, and large vehicles";
                case HANDICAPPED -> "Reserved for disabled persons";
            };
            System.out.println(type + ": " + description);
        }

        System.out.println("\n--- Pattern Matching with instanceof ---");
        Vehicle[] vehicles = {
            new Car("TEST1", "Owner1", null, "Red", 4),
            new Motorcycle("TEST2", "Owner2", null, "Black", false),
            new Truck("TEST3", "Owner3", null, "Blue", 3.5),
            new Van("TEST4", "Owner4", null, "White", 10)
        };

        for (var vehicle : vehicles) {
            var details = getVehicleDetails(vehicle);
            System.out.println(details);
        }

        System.out.println("\n--- Switch with Pattern Matching ---");
        for (var vehicle : vehicles) {
            var category = switch (vehicle) {
                case Car c when c.getNumberOfDoors() <= 2 -> "Sports Car";
                case Car c -> "Standard Car";
                case Motorcycle m when m.hasSidecar() -> "Motorcycle with Sidecar";
                case Motorcycle m -> "Standard Motorcycle";
                case Truck t when t.getLoadCapacity() > 5.0 -> "Heavy Truck";
                case Truck t -> "Light Truck";
                case Van v when v.getSeatingCapacity() > 10 -> "Large Van";
                case Van v -> "Standard Van";
            };
            System.out.println(vehicle.getLicensePlate() + " is a: " + category);
        }
    }

    private static String getVehicleDetails(Vehicle vehicle) {
        if (vehicle instanceof Car car) {
            return car.getLicensePlate() + " is a car with " + car.getNumberOfDoors() + " doors";
        } else if (vehicle instanceof Motorcycle motorcycle) {
            return motorcycle.getLicensePlate() + " is a motorcycle" +
                    (motorcycle.hasSidecar() ? " with sidecar" : "");
        } else if (vehicle instanceof Truck truck) {
            return truck.getLicensePlate() + " is a truck with " +
                    truck.getLoadCapacity() + " tons capacity";
        } else if (vehicle instanceof Van van) {
            return van.getLicensePlate() + " is a van with " +
                    van.getSeatingCapacity() + " seats";
        }
        return "Unknown vehicle type";
    }
}
