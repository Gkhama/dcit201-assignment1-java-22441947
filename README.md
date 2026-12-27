# DCIT 201 Assignment 1: Object-Oriented Programming Principles in Java

**Name:** Georgeo Khama  
**Student ID:** 22441947  
**Repository:** https://github.com/Gkhama/dcit201-assignment1-java-22441947

---

## How to Run Each Question

Open a terminal in the root folder of the repository and run each question separately:

### Question 1 - Encapsulation
```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

### Question 2 - Inheritance
```bash
cd q2-inheritance
javac *.java
java VehicleTest
```

### Question 3 - Polymorphism
```bash
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Question 4 - Abstraction
```bash
cd q4-abstraction
javac *.java
java NotificationTest
```

---

## Program Outputs

### Question 1 Output
```text
===== Q1 wallet test =====
-- deposits --
valid deposit 5000 to ama -> true
  [debug] deposit rejected, amount = -100.0
invalid deposit -100 to ama -> false
  [debug] deposit rejected, amount = 0.0
invalid deposit 0 to ama -> false
-- withdrawals --
  [debug] wrong pin
withdraw 500 with WRONG pin -> false
successful withdraw 1000 -> true
  [debug] not enough balance
withdraw more than balance (99999) -> false
-- transfer --
transfer 500 from ama to kwame -> true
transfer to null -> false
transfer to self -> false
-- daily limit --
deposit 5000 more to ama -> true
  [debug] would go over daily limit
withdraw 4500 (breaks daily limit) -> false
  [debug] would go over daily limit
withdraw 4000 (still ok, total 5000) -> false
-- pin change --
change pin with wrong old pin -> false
change pin 1234 -> 5678 -> true
change pin to 3 digit pin -> false
  [debug] wrong pin
old pin 1234 now works? -> false
new pin 5678 works? -> true
-- invalid phone --
caught bad phone: phone must be 10 digits
caught bad pin: pin must be 4 digits
-- final state --
Ama Mensah (024****567): GHS 8490.00
Kwame Boateng (020****321): GHS 500.00
ama txns: 5
kwame txns: 1
ama masked phone: 024****567
```

### Question 2 Output
```text
===== Q2 vehicle test =====
Reg: GR-1234-24 | Capacity: 15 | Route: Circle-Madina
   fare for 20.0 km = GHS 26.00
Reg: GT-5678-24 | Capacity: 4 | A/C: Yes
   fare for 20.0 km = GHS 60.00
Reg: GR-9999-24 | Capacity: 45 | Company: MMTC
   fare for 20.0 km = GHS 80.00
Reg: GT-1111-24 | Capacity: 30 | Company: VIP Transport | Wi-Fi: Yes
   fare for 20.0 km = GHS 165.00
```

### Question 3 Output
```text
===== Q3 payroll test =====
-- everyone --
ID: EMP001 | Name: Ama Serwaa | Role: Salaried | Pay: GHS 5000.00
ID: EMP002 | Name: Kwame Mensah | Role: Hourly | Pay: GHS 3800.00
ID: EMP003 | Name: Efua Owusu | Role: Commission | Pay: GHS 4000.00
ID: EMP004 | Name: Kofi Annan | Role: Intern | Pay: GHS 1200.00
total payroll = GHS 14000.00
-- bonuses for Kwame --
10% bonus = GHS 380.00
25% bonus = GHS 950.00
-- describe everyone --
Ama Serwaa is on a fixed amount of GHS 5000.00
Kwame Mensah worked 180.0 hours
Efua Owusu sold GHS 20000.00
Kofi Annan is on a fixed amount of GHS 1200.00
```

### Question 4 Output
```text
===== Q4 notification test =====
-- sendAll --
SMS -> 0241234567 : "Lecture starts at 10am today i..." (cost GHS 0.05)
Email -> ama@ug.edu.gh : "Your results are out, check Sa..." (cost GHS 0.00)
Push -> tok_abcdef123456 : "Faculty announcement!" (cost GHS 0.00)
FAILED to send SMS to 12345 (invalid recipient)
SMS -> 0207654321 : "Important notice for all stude..." (cost GHS 0.15)
FAILED to send Push to short (invalid recipient)
TOTAL COST = GHS 0.20
-- scheduleAll 2026-09-01 08:00 --
SMS to 0241234567 scheduled at 2026-09-01 08:00
Email to ama@ug.edu.gh scheduled at 2026-09-01 08:00
SMS to 0207654321 scheduled at 2026-09-01 08:00
```

---

## README Questions

### Question 1 - In Your README
`MoMoWallet` has no `setBalance()` and no `getPin()` because the balance and PIN are sensitive fields that must be protected. Every balance change has to go through `deposit()`, `withdraw()`, or `transfer()`, and PIN updates must go through `changePin()`, so the wallet can enforce validation rules and the daily limit. Providing `getPin()` would expose the user's secret PIN to outside code and allow unauthorized withdrawals. If `balance` were `public`, external code could directly set it to any positive or negative number without checking the PIN, checking sufficient funds, enforcing `DAILY_LIMIT`, or updating `transactionCount`.

### Question 2 - In Your README
**Class Hierarchy:**
```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

**Compiler error when overriding `getRegistrationNumber()` in `Taxi`:**
```text
Taxi.java:25: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```
**Explanation:** `getRegistrationNumber()` is declared `final` in the `Vehicle` superclass. In Java, a `final` method cannot be overridden by any subclass, ensuring that registration numbers always behave the same way across all vehicle types.

### Question 3 - In Your README
- **Compile-time polymorphism:** Shown in `Payroll` with the overloaded methods `calculateBonus(Employee e)` and `calculateBonus(Employee e, double percent)`. Both have the same name, and the compiler chooses which one to call at compile time based on the number of arguments passed.
- **Run-time polymorphism:** Shown when `HourlyEmployee`, `CommissionEmployee`, and `Intern` override `calculatePay()` and `getRole()`, and those methods are called on `Employee` references inside the `Employee[]` array.
- **Why each employee prints the correct role:** Even though the array type is `Employee[]`, each element in memory is still an actual instance of `Employee`, `HourlyEmployee`, `CommissionEmployee`, or `Intern`. Because `Employee.toString()` calls `getRole()` and `calculatePay()` instead of reading fields directly, Java uses dynamic method dispatch at run time to call the overridden `getRole()` method of the actual object.

### Question 4 - In Your README
**Compiler error when trying `new Notification(...)` in `main`:**
```text
NotificationTest.java:7: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hello");
                         ^
1 error
```
**Explanation:** `Notification` is an `abstract` class containing abstract methods (`getChannel()`, `isValidRecipient()`, and `getCost()`) that have no implementation bodies. Java does not allow direct instantiation of an abstract class because an incomplete object would not know how to run those abstract methods; only concrete subclasses (`SmsNotification`, `EmailNotification`, `PushNotification`) can be instantiated.

**Why `Notification` is an abstract class while `Schedulable` is an interface:**
`Notification` is an abstract class because all notification types share an "is-a" relationship, common fields (`recipient` and `message`), getters, and the shared `send()` method implementation. `Schedulable` is an interface because scheduling is an optional capability ("can-do" behavior) with no shared fields, and not every notification supports it (`SmsNotification` and `EmailNotification` implement `Schedulable`, whereas `PushNotification` does not).

---

## AI Tool Statement

AI tools (including Gemini) were used to assist simplifying parts of the Java classes, fixing syntax such as `instanceof` pattern matching, s, and structuring the `README.md` explanations. I reviewed the code, compiled and ran all test programs locally to verify every requirement, and prepared the repository for submission.