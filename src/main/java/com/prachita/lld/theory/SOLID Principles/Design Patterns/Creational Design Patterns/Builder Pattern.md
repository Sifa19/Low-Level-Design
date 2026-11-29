# Builder Pattern

## Definition
> It separates the construction of a complex object from its representation. It allows you to create different types and representations of an object using the same construction process.

The Builder Pattern builds a complex object step by step. It separates the construction of a complex object from its representation, so that the same construction process can create different representations.

---

## The Problem

Consider a `BurgerMeal` in your application. A burger must have some **mandatory components** like: `Bun` and `Patty`. It can also include **optional components** like: `Sides`, `Toppings`, and `Cheese`.

### Bad Code

```java
import java.util.*;

// Represents a customizable Burger Meal
class BurgerMeal {
    // Mandatory components
    private String bun;
    private String patty;

    // Optional components
    private String sides;
    private List<String> toppings;
    private boolean cheese;

    // Constructor trying to handle all combinations
    public BurgerMeal(String bun, String patty, String sides, List<String> toppings, boolean cheese) {
        this.bun = bun;
        this.patty = patty;
        this.sides = sides;
        this.toppings = toppings;
        this.cheese = cheese;
    }
}

class Main {
    public static void main(String[] args) {
        // Constructing the object with only required details
        BurgerMeal burgerMeal = new BurgerMeal("wheat", "veg", null, null, false);
    }
}
```

**Issues with this approach:**
- Even if the user doesn’t want toppings or sides, they still have to pass `null` explicitly. This clutters the object creation code.
- The user has to remember the order of parameters and their types. It becomes difficult to read when more optional parameters are added.

---

## Telescoping Constructor Anti-Pattern

To manage optional parameters, many developers try to solve this by writing multiple overloaded constructors—each with one more optional parameter than the last.

This is common in Java, which lacks support for optional or default parameters (unlike C++ or Python). Because of this limitation, developers are forced to create multiple constructor overloads to handle different combinations of parameters.

```java
class BurgerMeal {
    public BurgerMeal(String bun, String patty) { ... }
    public BurgerMeal(String bun, String patty, boolean cheese) { ... }
    public BurgerMeal(String bun, String patty, boolean cheese, String side) { ... }
    public BurgerMeal(String bun, String patty, boolean cheese, String side, String drink) { ... }
}
```

---

## Solution: Builder Pattern

```java
import java.util.*;

class BurgerMeal {

    // Fields in the Builder pattern are made final to ensure the constructed object is completely immutable.
    // This guarantees the object's state cannot be accidentally changed after creation, which prevents bugs
    // and makes it inherently safe to share across multiple threads.

    // Required components
    private final String bunType;
    private final String patty;

    // Optional components
    private final boolean hasCheese;
    private final List<String> toppings;
    private final String side;
    private final String drink;

    // The constructor of BurgerMeal is made private so that object creation is restricted to the Builder only.
    private BurgerMeal(BurgerBuilder builder) {
        this.bunType = builder.bunType;
        this.patty = builder.patty;
        this.hasCheese = builder.hasCheese;
        this.toppings = builder.toppings;
        this.side = builder.side;
        this.drink = builder.drink;
    }

    // This builder class holds the same fields as BurgerMeal. It ensures immutability and keeps construction controlled.
    public static class BurgerBuilder {

        // Required components
        private final String bunType;
        private final String patty;

        // Optional components
        private boolean hasCheese;
        private List<String> toppings;
        private String side;
        private String drink;

        // Only required fields (bunType, patty) are passed to the builder's constructor.
        // Everything else is optional and set via withXYZ() methods.
        public BurgerBuilder(String bunType, String patty) {
            this.bunType = bunType;
            this.patty = patty;
        }

        // Each method (like withCheese, withSide) returns the builder itself,
        // enabling method chaining in a fluent and readable manner.

        // Method to set cheese
        public BurgerBuilder withCheese(boolean hasCheese) {
            this.hasCheese = hasCheese;
            return this;
        }

        // Method to set toppings
        public BurgerBuilder withToppings(List<String> toppings) {
            this.toppings = toppings;
            return this;
        }

        // Method to set side
        public BurgerBuilder withSide(String side) {
            this.side = side;
            return this;
        }

        // Method to set drink
        public BurgerBuilder withDrink(String drink) {
            this.drink = drink;
            return this;
        }

        // Once all desired fields are set, calling .build() finalizes the object construction
        // and returns the BurgerMeal instance.
        public BurgerMeal build() {
            return new BurgerMeal(this);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        // Creating burger with only required fields
        BurgerMeal plainBurger = new BurgerMeal.BurgerBuilder("wheat", "veg")
                                    .build();

        // Burger with cheese only
        BurgerMeal burgerWithCheese = new BurgerMeal.BurgerBuilder("wheat", "veg")
                                        .withCheese(true)
                                        .build();

        // Fully loaded burger
        List<String> toppings = Arrays.asList("lettuce", "onion", "jalapeno");
        BurgerMeal loadedBurger = new BurgerMeal.BurgerBuilder("multigrain", "chicken")
                                        .withCheese(true)
                                        .withToppings(toppings)
                                        .withSide("fries")
                                        .withDrink("coke")
                                        .build();
    }
}
```