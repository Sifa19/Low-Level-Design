# Strategy Pattern

## Definition
> The Strategy Pattern is a behavioral design pattern that defines a family of algorithms, encapsulates each one in a different class, and makes them interchangeable at runtime depending on the context.

The Strategy Pattern enables selecting an algorithm's behavior at runtime by defining a set of strategies (algorithms), each encapsulated in its own class, and making them interchangeable via a common interface.

---

## The Problem

Consider a ride-matching service for a ride-hailing platform. The matching behavior changes depending on conditions such as proximity, surge areas, or airport queues.

```java
// Class implementing Ride Matching Service
class RideMatchingService {
    public void matchRider(String riderLocation, String matchingType) {
        // Match rider using different hardcoded strategies
        if (matchingType.equals("NEAREST")) {
            // Find nearest driver
            System.out.println("Matching rider at " + riderLocation + " with nearest driver.");
        } else if (matchingType.equals("SURGE_PRIORITY")) {
            // Match based on surge area logic
            System.out.println("Matching rider at " + riderLocation + " based on surge pricing priority.");
        } else if (matchingType.equals("AIRPORT_QUEUE")) {
            // Use FIFO-based airport queue logic
            System.out.println("Matching rider at " + riderLocation + " from airport queue.");
        } else {
            System.out.println("Invalid matching strategy provided.");
        }
    }
}

// Client Code
public class Main {
    public static void main(String[] args) {
        RideMatchingService service = new RideMatchingService();

        // Try different strategies
        service.matchRider("Downtown", "NEAREST");
        service.matchRider("City Center", "SURGE_PRIORITY");
        service.matchRider("Airport Terminal 1", "AIRPORT_QUEUE");
    }
}
```

**Issues with this approach:**
- **Violation of Open/Closed Principle:** Adding a new strategy (e.g., VIP rider matching) would require modifying the `RideMatchingService` class. This tightly couples strategy logic with the core class.
- **No Separation of Concerns:** The class handles both coordination (service logic) and implementation (strategy logic), which reduces flexibility.
- **Code Becomes Messy:** As more conditions are added, the number of `if-else` branches grows, making the code harder to maintain and read.

---

## Solution: Strategy Pattern

```java
import java.util.*;

// ==============================
// Strategy Interface
// ==============================
interface MatchingStrategy {
    void match(String riderLocation);
}

// ==============================
// Concrete Strategy: Nearest Driver
// ==============================
class NearestDriverStrategy implements MatchingStrategy {
    @Override
    public void match(String riderLocation) {
        System.out.println("Matching with the nearest available driver to " + riderLocation);
        // Distance-based matching logic
    }
}

// ==============================
// Concrete Strategy: Airport Queue
// ==============================
class AirportQueueStrategy implements MatchingStrategy {
    @Override
    public void match(String riderLocation) {
        System.out.println("Matching using FIFO airport queue for " + riderLocation);
        // Match first-in-line driver for airport pickup
    }
}

// ==============================
// Concrete Strategy: Surge Priority
// ==============================
class SurgePriorityStrategy implements MatchingStrategy {
    @Override
    public void match(String riderLocation) {
        System.out.println("Matching rider using surge pricing priority near " + riderLocation);
        // Prioritize high-surge zones or premium drivers
    }
}

// ==============================
// Context Class: RideMatchingService
// ==============================
class RideMatchingService {
    private MatchingStrategy strategy;

    // Constructor injection of strategy
    public RideMatchingService(MatchingStrategy strategy) {
        this.strategy = strategy;
    }

    // Setter injection for changing strategy dynamically
    public void setStrategy(MatchingStrategy strategy) {
        this.strategy = strategy;
    }

    // Delegates the matching logic to the strategy
    public void matchRider(String location) {
        strategy.match(location);
    }
}

// ==============================
// Client Code
// ==============================
public class Main {
    public static void main(String[] args) {
        // Using airport queue strategy
        RideMatchingService rideMatchingService = new RideMatchingService(new AirportQueueStrategy());
        rideMatchingService.matchRider("Terminal 1");

        // Using nearest driver strategy and later switching to surge priority
        RideMatchingService rideMatchingService2 = new RideMatchingService(new NearestDriverStrategy());
        rideMatchingService2.matchRider("Downtown");
        rideMatchingService2.setStrategy(new SurgePriorityStrategy());
        rideMatchingService2.matchRider("Downtown");
    }
}
```

**How it solves the issues:**
- **Open/Closed Principle:** New strategies can be added without modifying existing service code—just create a new class implementing `MatchingStrategy`.
- **Cleaner Code:** Eliminates complex `if-else` logic by delegating behavior to separate classes.
- **Separation of Concerns:** `RideMatchingService` is only concerned with coordination; the actual logic lies in strategy classes.

---

## Pros and Cons

### Pros
- **Supports the Open/Closed Principle (OCP):** New strategies can be added without modifying existing code, keeping the system extensible.
- **Easy to Add New Behaviors:** Each behavior is encapsulated in its own class, making it simple to plug in new logic.
- **Enables Runtime Behavior Changes:** Behavior can be changed dynamically at runtime by swapping strategy objects.
- **Encourages Composition Over Inheritance:** Promotes flexible design by favoring object composition rather than rigid class hierarchies.

### Cons
- **May Lead to Too Many Small Classes:** Each strategy is implemented in a separate class, which can increase code volume.
- **Requires Awareness of All Strategies:** The client needs to know which strategies exist and when to use each one.
- **Slight Overhead Due to Interfaces:** Involves extra structure around interfaces, which may be unnecessary for simple logic.
- **Slightly More Complex Than `if-else`:** For very simple cases, the Strategy Pattern may introduce more complexity than needed.