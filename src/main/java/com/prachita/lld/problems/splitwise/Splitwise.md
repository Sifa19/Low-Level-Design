# Splitwise Clone — Low-Level Design & Architecture

**Source:** [Build Splitwise Clone | Expense Splitting App | System Design](http://www.youtube.com/watch?v=cWtBZUAQpcc) by **Coder Army**

---

## 1. Functional Requirements
* **Group Management:** Users can join or leave a group.
* **Group Removal Constraint:** A user **cannot leave a group** until all of their pending expenses/balances in that group are settled.
* **Expenses & Settlements:** Users can add expenses and record settlements (actual payments happen outside the app via third-party tools).
* **Split Strategies:** Expenses can be split in multiple ways—**Equal**, **Exact** (unequal), or **Percentage**—and the design should be extensible for new strategies.
* **Individual Expenses:** Users can also add and settle 1-on-1 expenses outside of groups.
* **Notifications:** Whenever an expense is added or settled in a group, all group members receive real-time notifications.

---

## 2. Happy Flow
* A user interacts with the app containing multiple groups, each with a list of members.
* Actions like adding an expense or settling a balance update the relevant balances and trigger notifications to all members in the group.
* Users can also manage individual 1-on-1 transactions with friends outside groups.
* A **Debt Simplification** feature minimizes the total number of transactions needed to settle up within a group.

---

## 3. Design Patterns Used

| Pattern | Where It's Used |
| :--- | :--- |
| **Observer** | `User` acts as the observer; `Group` acts as the observable to notify members. |
| **Strategy** | `SplitStrategy` with `EqualSplit`, `ExactSplit`, and `PercentageSplit`. |
| **Factory** | `SplitFactory` creates the appropriate strategy based on `SplitType` enum. |
| **Facade & Singleton** | `Splitwise` acts as the main orchestrator/facade and singleton entry point. |

---

## 4. Core Classes
* **`Observer` & `User`:**
  * `Observer` defines an abstract `update(message)` method.
  * `User` stores `userId`, `name`, `email`, and a personal `balances` map (`Map<userId, double>`) for 1-on-1 expenses.
  * Positive balance = others owe you; Negative balance = you owe others.
* **`Split` & `Expense`:**
  * `Split` holds `userId` and `amount` (avoids confusing `Pair<first, second>` structures).
  * `Expense` stores `expenseId`, `description`, `totalAmount`, `paidByUserId`, `groupId` (empty for individual expenses), and a list of `Split` objects.
* **`SplitStrategy` & `SplitFactory`:**
  * `calculateSplit(amount, userIds, values)` returns a list of `Split` objects.
  * `SplitFactory` uses a static `getSplitStrategy(SplitType)` method to return `EqualSplit`, `ExactSplit`, or `PercentageSplit`.
* **`Group` (Observable):**
  * Holds `groupId`, `name`, a list of member `User` objects, `groupExpenses` (history map), and `groupBalances` (`Map<userId, Map<otherUserId, amount>>`).
  * Core methods: `addMember()`, `removeMember()` (checks `canUserLeaveGroup()`), `notifyMembers()`, `addExpense()`, `settlePayment()`, `updateGroupBalance()`, and `simplifyGroupDebts()`.
* **`DebtSimplifier`:**
  * Utility class with a static `simplifyDebts(groupBalances)` method that returns a simplified balance map.
* **`Splitwise` (Facade / Singleton):**
  * Stores maps of all users, groups, and expenses.
  * Delegates group operations to `Group` and directly manages individual 1-on-1 user expenses.

---

## 5. UML Class Diagram

```mermaid
classDiagram
    %% Enums
    class SplitType {
        <<enumeration>>
        EQUAL
        EXACT
        PERCENTAGE
    }

    %% Observer Pattern
    class Observer {
        <<abstract>>
        +update(message: string)* void
    }

    class User {
        -userId: string
        -name: string
        -email: string
        -balances: Map~string, double~
        +update(message: string) void
        +updateBalance(otherUserId: string, amount: double) void
        +getTotalOwed() double
        +getTotalOwing() double
    }

    Observer <|-- User : implements

    %% Split Models & Strategy Pattern
    class Split {
        -userId: string
        -amount: double
    }

    class SplitStrategy {
        <<abstract>>
        +calculateSplit(amount: double, userIds: List~string~, values: List~double~)* List~Split~
    }

    class EqualSplit {
        +calculateSplit(amount: double, userIds: List~string~, values: List~double~) List~Split~
    }

    class ExactSplit {
        +calculateSplit(amount: double, userIds: List~string~, values: List~double~) List~Split~
    }

    class PercentageSplit {
        +calculateSplit(amount: double, userIds: List~string~, values: List~double~) List~Split~
    }

    SplitStrategy <|-- EqualSplit : implements
    SplitStrategy <|-- ExactSplit : implements
    SplitStrategy <|-- PercentageSplit : implements
    SplitStrategy ..> Split : returns

    %% Factory Pattern
    class SplitFactory {
        +getSplitStrategy(type: SplitType)$ SplitStrategy
    }

    SplitFactory ..> SplitType : uses
    SplitFactory ..> SplitStrategy : creates

    %% Expense Model
    class Expense {
        -expenseId: string
        -description: string
        -totalAmount: double
        -paidByUserId: string
        -groupId: string
        -splits: List~Split~
    }

    Expense "1" *-- "*" Split : contains

    %% Debt Simplifier Utility
    class DebtSimplifier {
        +simplifyDebts(groupBalances: Map~string, Map~string, double~~)$ Map~string, Map~string, double~~
    }

    %% Group (Observable)
    class Group {
        -groupId: string
        -name: string
        -members: List~User~
        -groupExpenses: Map~string, Expense~
        -groupBalances: Map~string, Map~string, double~~
        -getUserById(userId: string) User
        +addMember(user: User) void
        +removeMember(userId: string) bool
        +notifyMembers(message: string) void
        +isMember(userId: string) bool
        +canUserLeaveGroup(userId: string) bool
        +updateGroupBalance(fromId: string, toId: string, amount: double) void
        +addExpense(desc: string, amount: double, paidById: string, userIds: List~string~, type: SplitType, values: List~double~) void
        +settlePayment(fromId: string, toId: string, amount: double) void
        +showGroupBalance() void
        +simplifyGroupDebts() void
    }

    Group "1" o-- "*" User : notifies / contains
    Group "1" *-- "*" Expense : tracks
    Group *-- DebtSimplifier : uses
    Group ..> SplitFactory : uses

    %% Facade / Singleton
    class Splitwise {
        -instance: Splitwise$
        -users: Map~string, User~
        -groups: Map~string, Group~
        -expenses: Map~string, Expense~
        -Splitwise()
        +getInstance()$ Splitwise
        +createUser(name: string, email: string) User
        +getUser(userId: string) User
        +createGroup(name: string) Group
        +getGroup(groupId: string) Group
        +addUserToGroup(userId: string, groupId: string) void
        +removeUserFromGroup(userId: string, groupId: string) void
        +addExpenseToGroup(groupId: string, desc: string, amount: double, paidById: string, userIds: List~string~, type: SplitType, values: List~double~) void
        +settlePaymentInGroup(groupId: string, fromId: string, toId: string, amount: double) void
        +addIndividualExpense(desc: string, amount: double, paidById: string, toUserId: string, type: SplitType, values: List~double~) void
        +settleIndividualPayment(fromId: string, toId: string, amount: double) void
        +showUserBalance(userId: string) void
        +showGroupBalances(groupId: string) void
        +simplifyGroupDebts(groupId: string) void
    }

    Splitwise o-- User : manages
    Splitwise o-- Group : manages
    Splitwise o-- Expense : manages
    Splitwise ..> SplitFactory : uses