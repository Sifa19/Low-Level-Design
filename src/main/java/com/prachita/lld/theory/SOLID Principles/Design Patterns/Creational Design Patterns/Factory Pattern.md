# Factory Pattern

## Definition
> It provides an interface for creating objects that allows subclasses to alter the type of objects that will be created.

Rather than calling a constructor directly to create an object, we use a factory method to create the object based on some input or condition.

**When it is used:**
- The client code needs to work with multiple types of objects.
- The decision of which class to instantiate must be made at runtime.
- The instantiation process is complex or needs to be controlled.

---

## Basic Structure of Factory Pattern
- **Product:** An interface or abstract class that defines the methods the product must implement.
- **Concrete Product:** A class that implements the Product interface.
- **Factory:** A class that returns different concrete products based on input.

---

## The Problem (Bad Code)

```java
// Logistics Interface
interface Logistics {
    void send();
}

// Class implementing the Logistics Interface
class Road implements Logistics {
    @Override
    public void send() {
        System.out.println("Sending by road logic");
    }
}

// Class implementing the Logistics Interface
class Air implements Logistics {
    @Override
    public void send() {
        System.out.println("Sending by air logic");
    }
}

// Class implementing Logistics Service
class LogisticsService {
    public void send(String mode) {
        if (mode.equals("Air")) {
            Logistics logistics = new Air();
            logistics.send();
        } else if (mode.equals("Road")) {
            Logistics logistics = new Road();
            logistics.send();
        }
    }
}

// Driver code
class Main {
    public static void main(String[] args) {
        LogisticsService service = new LogisticsService();
        service.send("Air");
        service.send("Road");
    }
}
```

**Issues:**
- **Tight Coupling:** `LogisticsService` depends directly on `Air` and `Road` classes.
- Adding a new mode (e.g., `Drone`, `Ship`) requires modifying existing code.
- Repeated instantiation and `send()` logic.

---

## Solution: Factory Pattern

```java
// Product: Logistics Interface
interface Logistics {
    void send();
}

// Concrete Product Class: Road
class Road implements Logistics {
    @Override
    public void send() {
        System.out.println("Sending by Road");
    }
}

// Concrete Product Class: Air
class Air implements Logistics {
    @Override
    public void send() {
        System.out.println("Sending by Air");
    }
}

// Factory Class: taking care of logistics
class LogisticsFactory {
    public static Logistics getLogistics(String mode) {
        if (mode.equalsIgnoreCase("Air")) return new Air();
        else if (mode.equalsIgnoreCase("Road")) return new Road();

        throw new IllegalArgumentException("Unknown Logistic mode: " + mode);
    }
}

// Logistics Service (client-side class)
class LogisticsService {
    public void send(String mode) {
        Logistics logistics = LogisticsFactory.getLogistics(mode);
        logistics.send();
    }
}

public class Main {
    public static void main(String[] args) {
        LogisticsService service = new LogisticsService();
        service.send("Air");
        service.send("Road");
    }
}
```

**Benefits:**
- The object creation logic is moved to `LogisticsFactory`.
- The `LogisticsService` class now only focuses on business logic.
- Adding a new mode (e.g., `Ship`) only requires modifying the factory, not the service.