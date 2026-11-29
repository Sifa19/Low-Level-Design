# Singleton Pattern

## Definition
> Singleton Pattern ensures that a class has only one instance throughout the application lifecycle and provides a global point of access to that instance.

---

## Real-World Analogies

### 1. The Operating System Printer Spooler
In an office there is a single shared printer. When multiple employees send documents to a single printer, if each computer is allowed to talk to the printer directly, the printer will get overwhelmed—leading to printing of documents in jumbled order, or a device crash.

The **Printer Spooler** is a background service that manages all print jobs. All print requests are sent to one centralized Spooler instance that queues and handles the tasks in order.

### 2. Logging Service
Every part of an application writes a log. If each part creates its own new logger instance, the result will be: overwritten logs, multiple file handles, and synchronization issues.

Instead, if there is only one logger instance, all parts of the program will write to the same log file in a controlled manner.

---

## Key Components of Singleton Pattern
1. **Private Constructor:** Prevents instantiation from outside the class.
2. **Static Variable:** Holds the single instance of the class.
3. **Public Static Method:** Provides a global access point to get the instance.

---

## Implementation of Singleton Pattern

### 1. Eager Loading (Early Initialization)
The singleton instance is created as soon as the class is loaded, regardless of whether it's ever used.

- **Pros:** Easy to implement and thread-safe without any extra handling.
- **Cons:** Memory wastage if it is never used. Not suitable for heavy objects.

```java
class EagerSingleton {
    private static final EagerSingleton instance = new EagerSingleton();

    // Private constructor: prevents creating a new instance using the new keyword
    private EagerSingleton() {}

    // Always returns the same instance
    public static EagerSingleton getInstance() {
        return instance;
    }
}
```

---

### 2. Lazy Loading
The Singleton instance is created only when it's needed, i.e., the first time the `getInstance()` method is called.

- **Pros:** Saves memory as object creation is deferred until required.
- **Cons:** Not thread-safe and requires synchronization in multi-threaded environments.

```java
class LazySingleton {
    private static LazySingleton instance;

    // Private constructor: prevents creating a new instance using the new keyword
    private LazySingleton() {}

    // Always returns the same instance
    public static LazySingleton getInstance() {
        // If object is not created
        if (instance == null) {
            instance = new LazySingleton();
        }
        // Otherwise the already created object is returned
        return instance;
    }
}
```

---

## Thread Safety: A Critical Concern in Singleton Pattern
In a multi-threaded application, if two threads simultaneously call `getInstance()` for the first time while the instance hasn't been created yet, both threads pass the `null` check and end up creating two different instances.

---

## Different Ways to Achieve Thread Safety

### 1. Synchronized Method
By synchronizing the method that creates the instance, we can prevent multiple threads from creating separate instances at the same time.

- **Pros:** Thread-safe without complex logic.
- **Cons:** Every call to `getInstance()` is synchronized, even after the instance is created. It may slow down the application in high-concurrency scenarios.

```java
class LazySynchronizedMethodSingleton {
    private static LazySynchronizedMethodSingleton instance;

    // Private constructor: prevents creating a new instance using the new keyword
    private LazySynchronizedMethodSingleton() {}

    // Always returns the same instance
    public static synchronized LazySynchronizedMethodSingleton getInstance() {
        // If object is not created
        if (instance == null) {
            instance = new LazySynchronizedMethodSingleton();
        }
        // Otherwise the already created object is returned
        return instance;
    }
}
```

---

### 2. Double-Checked Locking
We check if the instance is `null` before acquiring the lock. If it is, then we synchronize the block and check again. This reduces the overhead of synchronization after the instance is created.

- **Pros:** Efficient as synchronization happens only once.
- **Cons:** More complex.

```java
class LazyDoubleCheckedLockingSingleton {
    // volatile keyword ensures changes made by one thread are visible to others.
    // Without volatile, one thread might create the Singleton instance, but other threads
    // may not see the updated value due to caching. volatile ensures that the instance is
    // always read from main memory, so all threads see the most up-to-date version.
    private static volatile LazyDoubleCheckedLockingSingleton instance;

    // Private constructor: prevents creating a new instance using the new keyword
    private LazyDoubleCheckedLockingSingleton() {}

    // Always returns the same instance
    public static LazyDoubleCheckedLockingSingleton getInstance() {
        // The outer if check avoids synchronization once the instance is created
        if (instance == null) {
            synchronized (LazyDoubleCheckedLockingSingleton.class) {
                // The inner if inside synchronized ensures that only one thread creates the instance
                if (instance == null) {
                    instance = new LazyDoubleCheckedLockingSingleton();
                }
            }
        }
        // Otherwise the already created object is returned
        return instance;
    }
}
```

---

### 3. Bill Pugh Singleton
This is a highly efficient way to implement the Singleton pattern. It uses a static inner helper class to hold the Singleton instance. The instance is created only when the inner class is loaded, which happens only when `getInstance()` is called for the first time.

```java
public class Singleton {
    // Private constructor
    private Singleton() {}

    // Static inner class to hold the Singleton instance
    // The Singleton instance is not created until getInstance() is called.
    // The static inner class (Holder) is not loaded until referenced, thanks to Java's class loading mechanism.
    private static class Holder {
        private static final Singleton INSTANCE = new Singleton();
    }

    // Public method to return the Singleton instance
    public static Singleton getInstance() {
        return Holder.INSTANCE;
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}
```