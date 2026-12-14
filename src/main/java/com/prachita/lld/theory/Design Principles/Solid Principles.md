# SOLID PRINCIPLES
- Five design guidelines used to build system that are maintainable, scalable and roubust.
- These principles help developers to create code that is modular, flexible and easier to understand.

---

## 1. Single Responsibility Principle (SRP)

**Definition:**
> A class should have only one reason to change, meaning it should only have one responsibility.

This principle states that a class should only have one functionality. If a class handles multiple responsibility, it becomes difficult to maintain and update and might lead to unindented side effects.

**Example:**
Consider the following example where a class that both calculates employee salary and generates reports. Instead, these responsibilities should be split into separate classes,so that changes in salary calculation do not affect report generation.

---

## 2. Open/Closed Principle (OCP)

**Definition:**
> A class should be open to extension but closed for modification.

This means we should be able to add new functionality to a class without modifying its existing code.
This is achieved through polymorphism and sbstraction.

**Example:**
a payment processor that handles different payment types using a conditional statement. Every time a new payment method is required, you have to open this class and edit the if/else block. This risks breaking existing payment methods and requires re-testing the whole class.

```java
// Violates the Open/Closed Principle
public class PaymentProcessor {
    public void ProcessPayment(string paymentType, decimal amount) {
        if (paymentType == "CreditCard") {
            // Process credit card logic
        } else if (paymentType == "PayPal") {
            // Process PayPal logic
        }
        // If a new payment type (e.g., "Crypto") is added, 
        // you MUST modify this class.
    }
}
```

This can be fixed by introducing an interface. New features are then added by creating new classes rather than editing old code.

```java
public interface IPaymentMethod {
    void Pay(decimal amount);
}

public class CreditCardPayment : IPaymentMethod {
    public void Pay(decimal amount) {
        // Credit card specific logic
    }
}

public class PayPalPayment : IPaymentMethod {
    public void Pay(decimal amount) {
        // PayPal specific logic
    }
}

//Now the class is closed for modification and still we can add new functionality.
public class PaymentProcessor {
    public void ProcessPayment(IPaymentMethod paymentMethod, decimal amount) {
        paymentMethod.Pay(amount);
    }
}
```

If you need to add a new payment method (like `CryptoPayment`), you simply create a new class implementing `IPaymentMethod`. You never have to touch or recompile the `PaymentProcessor` class.

---

## 3. Liskov Substitution Principle (LSP)

**Definition:**
> Subtypes should be substitutable for their base types without altering the correctness of the program.

This principle ensures that derived classes extend base classes without changing their behaviour. If a subclass changes how the base class behaves unexpectedly, it breaks the system.

**Analogy:**
> A wall outlet. You expect that any appliance with a standard plug—like a lamp, a fan, or a toaster—can be plugged into that outlet and work safely. The outlet doesn't care exactly what is plugged in, as long as it behaves like a standard electrical device.

LSP means same: A child class must be able to completely replace its parent class without breaking the program.

**Example:**
An online store, and that supports different ways for customers to pay.

By assuming that every payment method needs to connect to the internet and process the payment instantly online. but later on COD is required to be added as payment method.

```java
// Parent class
class PaymentProcessor {
    public void generateInvoice() {
        System.out.println("Invoice generated successfully.");
    }
    public void processOnlinePayment(double amount) {
        System.out.println("Charging $" + amount + " online.");
    }
}

// Subclass that breaks the promise
class CashOnDeliveryProcessor extends PaymentProcessor {
    @Override
    public void processOnlinePayment(double amount) {
        // Throws a runtime exception because COD cannot be processed online
        throw new UnsupportedOperationException("Error: Cannot process cash online!");
    }
}

public class Main {
    public static void main(String[] args) {
        // A generic payment processor list
        PaymentProcessor payment = new CashOnDeliveryProcessor();
        
        // This will compile, but crash the program at runtime!
        payment.processOnlinePayment(100.0);
    }
}
```

To fix this, change the parent class so it only promises things that every payment method can actually do—like calculating taxes or generating a receipt. The "online" part is separated.

```java
// 1. Base parent class with shared behavior for all payments
class PaymentProcessor {
    public void generateInvoice() {
        System.out.println("Invoice generated successfully.");
    }
}

// 2. Specialized parent class only for online-capable payments
class OnlinePaymentProcessor extends PaymentProcessor {
    public void processOnlinePayment(double amount) {
        System.out.println("Charging $" + amount + " through the online gateway.");
    }
}

// 3. Credit Card is a safe online payment subclass
class CreditCardProcessor extends OnlinePaymentProcessor {
    @Override
    public void processOnlinePayment(double amount) {
        System.out.println("Connecting to Visa/Mastercard network to charge $" + amount + ".");
    }
}

// 4. Cash on Delivery inherits only from the base payment (no fake online methods)
class CashOnDeliveryProcessor extends PaymentProcessor {
    public void arrangeDeliveryCollection(double amount) {
        System.out.println("Driver instructed to collect $" + amount + " in cash upon delivery.");
    }
}

public class Main {
    public static void main(String[] args) {
        // Now you explicitly type it as an OnlinePaymentProcessor
        OnlinePaymentProcessor onlinePayment = new CreditCardProcessor();
        onlinePayment.processOnlinePayment(150.0); // Works safely!

        // Cash on Delivery is handled separately without breaking rules
        CashOnDeliveryProcessor codPayment = new CashOnDeliveryProcessor();
        codPayment.generateInvoice();
        codPayment.arrangeDeliveryCollection(150.0); // Works safely!
    }
}
```

---

## 4. Interface Segregation Principle (ISP)

**Definition:**
> A class should not be forced to implement interfaces it does not use.
> Avoiding unnecessary dependencies in classes.

Rather than having large, monolithic interfaces, we should have smaller, more specific ones. This prevents unnecessary method implementations in classes that don't need them.

**Example:**

```java
import java.util.*;

interface Worker {
    void work();
    void eat();
}

class Robot implements Worker {
    public void work() { System.out.println("Robot working"); }
    public void eat() { throw new UnsupportedOperationException("Robots don't eat!"); }
}
```

```java
import java.util.*;

interface Workable {
    void work();
}

interface Eatable {
    void eat();
}

class Human implements Workable, Eatable {
    public void work() { System.out.println("Human working"); }
    public void eat() { System.out.println("Human eating"); }
}

class Robot implements Workable {
    public void work() { System.out.println("Robot working"); }
}
```

---

## 5. Dependency Inversion Principle (DIP)

**Definition:**
> High-level modules should not depend on low-level modules. Both should depend on abstractions.

Instead of directly depending on concrete classes, we should depend on interfaces or abstract classes. This makes the system more flexible and decoupled.

**Analogy:**
> When you plug a lamp into a wall outlet, the lamp doesn't care if the electricity is coming from a nuclear power plant, a wind turbine, or a solar panel. The wall outlet acts as an abstraction (the contract). As long as the plug fits the socket, it works.
>
> If the lamp was hardwired directly to a specific solar panel in your backyard, you wouldn't be able to move the lamp to another room or use a different power source without rewriting or destroying the wiring.

**Example:**
In a checkout system. Initially, PayPal is used for transactions. PayPal service hardecoded directly into the main checkout logic.

```java
// Low-level module (The specific tool)
class PayPalPayment {
    public void makePayment(double amount) {
        System.out.println("Processing $" + amount + " through PayPal API...");
    }
}

// High-level module (The core business logic)
class CheckoutProcessor {
    // VIOLATION: Hardcoded dependency on the specific PayPal class
    private PayPalPayment payPal = new PayPalPayment();

    public void completeOrder(double total) {
        // Core business logic is tightly locked to PayPal
        payPal.makePayment(total);
    }
}
```

when its needed to accept Stripe or Apple Pay, the code needs to change, rewritten, and it breaks the `CheckoutProcessor` class every time payment vendors chnages.

```java
// 1. The Abstraction (The universal payment contract)
interface PaymentGateway {
    void processTransaction(double amount);
}

// 2. Low-level modules implement the interface (The specific tools)
class PayPalGateway implements PaymentGateway {
    @Override
    public void processTransaction(double amount) {
        System.out.println("Routing $" + amount + " safely through PayPal Secure Gateway.");
    }
}

class StripeGateway implements PaymentGateway {
    @Override
    public void processTransaction(double amount) {
        System.out.println("Charging card for $" + amount + " via Stripe APIs.");
    }
}

class ApplePayGateway implements PaymentGateway {
    @Override
    public void processTransaction(double amount) {
        System.out.println("Authorising bio-metric payment of $" + amount + " via Apple Pay.");
    }
}

// 3. High-level module depends ONLY on the abstraction
class CheckoutProcessor {
    private final PaymentGateway paymentGateway;

    // The tool is passed in from the outside (Constructor Injection)
    public CheckoutProcessor(PaymentGateway paymentGateway) {
        this.paymentGateway = paymentGateway;
    }

    public void completeOrder(double total) {
        System.out.println("Validating items in cart...");
        // Core logic doesn't care WHO processes it, just that it gets done!
        paymentGateway.processTransaction(total);
        System.out.println("Order marked as PAID successfully.\n");
    }
}

// 4. Putting it all together
public class Main {
    public static void main(String[] args) {
        // User chooses PayPal at checkout
        PaymentGateway userChoicePayPal = new PayPalGateway();
        CheckoutProcessor cart1 = new CheckoutProcessor(userChoicePayPal);
        cart1.completeOrder(49.99);

        // A different user chooses Stripe (Credit Card) at checkout
        PaymentGateway userChoiceStripe = new StripeGateway();
        CheckoutProcessor cart2 = new CheckoutProcessor(userChoiceStripe);
        cart2.completeOrder(120.50);
        
        // Swapping to Apple Pay is just as seamless
        PaymentGateway userChoiceApple = new ApplePayGateway();
        CheckoutProcessor cart3 = new CheckoutProcessor(userChoiceApple);
        cart3.completeOrder(15.00);
    }
}
```

---

## Conclusion:
The SOLID principles help in building scalable, maintainable, and flexible software.
- **SRP** ensures that classes have a single responsibility.
- **OCP** allows extending functionality without modifying existing code.
- **LSP** ensures that subclasses do not break the behavior of base classes.
- **ISP** prevents forcing classes to implement unnecessary methods.
- **DIP** promotes dependency on abstractions rather than concrete implementations.d