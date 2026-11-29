### How to Approach a Low-Level Design (LLD) Interview

NOTE: Dont add unecessary details as there is time limit for the interview.

# **1.Clarify Requirements**  (5 MINS)

Before diving into the design, understand the requirements. this will ensure that you and interviewr are on same page.

- Functional Requirements
    Core features and functionality of the system.
    Eg: In parking lot the functional requirements could be parking spot avaiability, parking car, unparking car, payment based on conditions.

- Non Functional Requirements.
    Performance and behaviour of system. Scalability, Latency, Availability and Security.

NOTE: 
    > Focus on main features.
    > Explain the key workflow.
    > Identify the constraints.

# **2.Identify Core Entity** (5 TO 10 MINS)

- Core entities are the primary objects that drive the functionality and structure of the system.

Eg: In a parking lot system, the core entities might be Car, ParkingSlot, and Ticket.

- Include Attributes, Responsibilities, and Relationships Between Entities
    - Attributes define the data associated with each entity.
    - Responsibilities describe what each entity must be able to do.
    - Relationships outline how entities work together or depend on each other.

- Mention Auxiliary/Supporting Entities If Required
Eg: In a parking lot system, supporting entities could be ParkingFee or Payment.

NOTE: 
    > Indetify Core Enities to the problem.
    > Clarify the role each entity plays in the system.
    > Avoid introducing too mant irrelevant entities.

# **3.Interaction Flow** (5 MINS)

- Break down the entire system flows in to smaller ones.
Eg: In praking lot the flows can be parking the car, unparking the car.

- illustrate the step-by-step flow of data or actions that take place during interactions. include both internal and external interactions.
    > Internal Service Interactions: How internal services communicate with one another within the system
    >External System Calls: Illustrating interactions with external systems such as payment gateways, third-party services, or notifications systems.


- Both internal and external interactions must be well-defined to avoid miscommunication.

# **4.Define Relationships** (20 MINS)

- Define the class structures and relationships.
- Use OOP principles and the SOLID principles to create a well-structured design.
- Include Interfaces, Abstract Classes, and Concrete Implementations.

- Divide the sytem into layers Controller, Service, Repository and DTO. (Seperation of concerns)

- If its is machine coding round, code up this entities.

# **5.Core Use Cases** (10 TO 20 MINS)
- Define the core use cases and methods.

- For machine coding round, code it.

- Discuss the functinality and edge cases.

# **6.Apply Design Patterns** (5 TO 10 MINS)

- For each major component or feature in the system, choose appropriate design patterns to guide your solution.

- Common Design Patterns:
    Singleton Pattern: Useful when you need to ensure that a class has only one instance and provides a global point of access to that instance.
    Factory Pattern: Ideal for creating objects without specifying the exact class of object that will be created. This helps in decoupling the code from specific classes.
    Observer Pattern: Useful for designing a subscription mechanism where one object (the subject) notifies other objects (observers) about changes in its state.
    Strategy Pattern: Useful when you need to select one of many algorithms at runtime. It defines a family of algorithms, encapsulates each one, and makes them interchangeable.

- Discuss the pattern constantly, write clean code, scalable and modular code.

Clean code practices include:
    Meaningful Naming: Use descriptive names for classes, methods, and variables so that their purpose is immediately clear.
    Consistent Formatting: Follow a consistent code style for indentation, spacing, and line breaks.
    Modularity: Break down the system into small, independent components that are easy to test and maintain.
    Documentation: Document complex or critical parts of the system to ensure that future developers can easily understand them.

# **7.Edge Cases** (5 TO 10 MINS)
- Discuss Edge Cases, Failure Scenarios, and System Limits

# **8.Discuss Future Add-ons** (5 MINS)

# **IMP NOTE**
> Stick to the functional requirement provided by the intervierver, do not add extra to it.
> Discuss what you are doing with the interviewr and ask them before moving on the next step.
> If its a machine coding rounf you will require to write the code,but if it is not just focus on design and architecture during the discussion. Use pseudocode to describe the algorithm and logic only if needed.
> Code the necessary functionality and use print statement to return dummy responses for others.
> Interviewers generally assess several key areas during a system design interview:
    - Handling Edge Cases: Ability to identify and address edge cases and failure scenarios.
    - OOP, SOLID Principles: Understanding and applying object-oriented principles and the SOLID design principles.
    - System Design: How well you can structure and design the system architecture for scalability and performance.