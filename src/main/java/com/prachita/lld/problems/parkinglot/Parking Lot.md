
# FUNCTIONAL REQUIREMENT

Entry Flow:
- Vehicle arrives at the gate.
- Generate ticket and assign slot based on vehicle type.
- Mark slot as occupied.
- Return EntryResult with success/failure status.

Exit Flow:
- User presents ticket at exit.
- Calculate fee based on pricing rules (minimum of flat and hourly pricing).
- Process payment through payment gateway.
- Release slot and generate receipt.
- Return ExitResult with success/failure status.

Admin Configurations:
- Add/Edit/Delete Floors and Slots.
- Define pricing rules based on vehicle type (flat and hourly rates).
- update flat and hourly pricing for vehicle type.
- view current praking status.

### Non - Functional Requirements:
- Scalability: Must support multiple parking lot and thousands of slots.
- Consistency: Consistence of slot allocation and release.
- Avalability: High availability for Entry/Exit even during payment gateway failure.
- Latency: Low Latency (<500ms) for ticket generation and exit process.
- Extensibility: Easily add new vehicle types, pricing strtergies or gateways.
- Security: Role-based access for admin actions.

### Edge Cases to handle
- Payment Server Failure: Human can overide the system and take payment via cash.
- Ticket Lost.
- CLock skew - system time validation (V.IMP)
                eg: 1hr:01min should not be considered as 2hrs.
- Slot State Mismatch: Slot marked as occupied even though it is not.

``Interview Tip: Always ask the interviewer to confirm the requirements before jumping into code. It shows clarity and alignment.``

# CORE ENTITY

**Vehicle**	    id, licensePlate, vehicleType
**ParkingSlot**	id, slotType, isOccupied, floorNumber
**Floor**   	id, floorNumber, slots
**Ticket**  	id, vehicleId, slotId, entryTime, isActive
**Receipt**  	id, ticketId, exitTime, totalFee, paymentStatus
**PricingRule**	id,vehicleType, ratePerHour, flatRate, ruleType
**Payment** 	id, ticketId, amount, gateway, status
**DTO: EntryResult/ExitResult**  success, data, message

``Interview Tip: Model your entities using enums and flags where applicable. It adds clarity and control. ``

# FLOWS
Entry Flow
    - Vehicle arrives
    - Slot allocated
    - Ticket generated
    - Slot marked as occupied

Exit Flow
    - Ticket scanned
    - Fee calculated
    - Payment processed (with retries)
    - Receipt generated
    - Slot released
    - Ticket deactivated

Admin Flow
    - Add floor
    - Add slot
    - Update pricing

`Interview Tip: Draw simple flow diagrams if you're at the whiteboard or use sequence steps clearly when virtual.`
# RELATIONSHIPS

- design the architecture layers of the system in a structured way, ensuring separation of concerns and modularity.
**Client Layer → Controller Layer → Service Layer → Repository Layer → Domain Layer**

- The `Client Layer` is responsible for user interaction and presenting information to the user.
- The `Controller Layer` handles incoming requests from the client and delegates the tasks to the appropriate service.
- The `Service Layer` contains the business logic, such as ticket generation and fee calculation.
- The `Repository Layer` manages data access and persistence.
- The `Domain Layer` defines the core entities like vehicles, slots, tickets, etc.

**Controllers**
    > EntryController.enterVehicle()
    > ExitController.exitVehicle()
    > AdminController.addFloor(), addSlot(), updatePricing()

**Services**
    > TicketService: Generates and retrieves tickets
    > SlotService: Allocates and releases parking slots
    > PricingService: Calculates fees based on parking duration and type
    > PaymentService: Processes payments for parking tickets
    > ReceiptService: Generates receipts after payment
    > AdminService: Handles administrative tasks like adding floors, updating pricing, and slot management

**Repositories**
    >TicketRepository, SlotRepository, FloorRepository, PricingRuleRepository, PaymentRepository
    > Each repository will manage CURD operations.

``Interview Tip: Discuss layering and interfaces to show that you understand separation of concerns.``

# IMPLEMENT CORE USE CASES

Entry Use Case
    enterVehicle() → SlotService.allocateSlot() → TicketService.generateTicket() → TicketRepository.save() → Return EntryResult
Exit Use Case:
    exitVehicle() → Get Ticket → Calculate Fee → Process Payment (with retries) → Release Slot → Generate Receipt → Return ExitResult
Admin Use Cases:
    addFloor() : Save new floor
    addSlot() : Save new slot
    updatePricing() : Update pricing rules

``Interview Tip: During interviews, make sure to map each use case directly to the services and repositories it interacts with. This shows clarity in your design and ensures the workflow is easily understandable.``

# APPLY OOP PRINCIPLES & DESIGN PATTERNS

Design Pattern Used:
    Adapter Pattern: Abstraction of payment gateways
    Repository Pattern: Isolation of database operations
    Service Layer Pattern: Centralization of business logic

OOP and SOLID Principles Applied:
    > SRP (Single Responsibility Principle): Each class has one clear responsibility
    > ISP (Interface Segregation Principle): Role-specific interfaces (e.g., for payment)
    > DIP (Dependency Inversion Principle): Services depend on interfaces, not concrete implementations
    > Open/Closed Principle: The system is open for extension but closed for modification
    > Encapsulation: Domain entities encapsulate both data and behavior

``Interview Tip: Highlight how applying these design patterns and principles ensures the system is both flexible and easy to extend, allowing for new features like additional payment gateways or vehicle types without major code changes.``

# Handling Edge Cases

**Lost ticket**	
    Provide admin override functionality to manually validate and process the exit.
**Payment failure**
    Implement retry logic through the PaymentGatewayAdapter to handle payment failures (e.g., due to network issues).
**Mismatched vehicle type**
	Ensure validation of vehicle type during entry and exit, allowing the system to reject incompatible vehicle-slot assignments.
**Clock issues**
	Use a centralized time service to ensure consistent timestamps across all services and avoid issues like clock skew.
**Slot state mismatch**
	Implement a reconciliation service to periodically check and correct discrepancies between the system’s slot states and the database.

``Interview Tip: Mention failure scenarios to show you think beyond the happy path.``