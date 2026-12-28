# DCIT 201 Assignment 1: OOP in Java

Name: Desmond Akordor Brain Acquah  
Student ID: 22442634  
Repository: https://github.com/braindesmond5-boop/dcit201-assignment1-java-22442634

## Use of AI

I used AI tool (Claude) to assist me with this assignment.

## Question 1: Encapsulation

```
cd q1-encapsulation
javac *.java
java WalletTest
```

Output:

```
Deposit 8000: true
Deposit -50: false
Withdraw 100 with wrong PIN: false
Withdraw 500: true
Transfer 1000 to Kofi: true
Transfer to same wallet: false
Transfer to null: false
Kofi withdraws 2000 (more than balance): false
Withdraw 4000 (over daily limit): false
Change PIN with wrong old PIN: false
Change PIN to 12a4: false
Change PIN to 5678: true
Withdraw 100 with old PIN: false
Withdraw 100 with new PIN: true
Invalid phone: Phone number must be 10 digits starting with 0
Invalid PIN: PIN must be exactly 4 digits
Ama Mensah (024****567): GHS 6400.00
Kofi Boateng (055****543): GHS 1000.00
Ama's transactions: 4
Kofi's transactions: 1
```

**Why is there no setBalance() or getPin()?**

The balance should only change through deposit, withdraw and transfer, because those methods check the rules first. A setBalance() would let any code put in any amount and skip the checks. A getPin() would let other code read the PIN and then use it to withdraw money. The class only needs to check a PIN, never to give it out.

If balance were public, someone could write `wallet.balance = 1000000;` or make it negative. The daily limit and the transaction count would not be updated, so the records would be wrong.

## Question 2: Inheritance

```
cd q2-inheritance
javac *.java
java VehicleTest
```

Output:

```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Reg: AS-4321-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 80.00
Reg: GE-8765-24 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 135.00
```

**Class hierarchy**

```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

**Overriding getRegistrationNumber() in Taxi**

I added this method to Taxi:

```java
@Override
public String getRegistrationNumber() {
    return "X";
}
```

The compiler gave this error:

```
Taxi.java:25: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

The method is marked `final` in Vehicle, which means subclasses are not allowed to replace it. This makes sure every vehicle returns its real registration number.

## Question 3: Polymorphism

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

Output:

```
S001 | Akosua Owusu | Salaried | GHS 4500.00
H002 | Yaw Darko | Hourly | GHS 3500.00
C003 | Efua Sarpong | Commission | GHS 2750.00
I004 | Kwame Asante | Intern | GHS 1200.00
Total payroll: GHS 11950.00
Default bonus for Akosua Owusu: GHS 450.00
15% bonus for Akosua Owusu: GHS 675.00
Akosua Owusu is on a fixed amount
Yaw Darko worked 170.0 hours
Efua Sarpong sold GHS 15000.00
Kwame Asante is on a fixed amount
```

**Compile-time and run-time polymorphism**

Compile-time polymorphism is method overloading. Payroll has two calculateBonus methods, one taking only an Employee and one taking an Employee and a percent. The compiler picks one from the arguments.

Run-time polymorphism is method overriding. HourlyEmployee and CommissionEmployee override calculatePay(), and HourlyEmployee, CommissionEmployee and Intern override getRole(). The calls `e.calculatePay()` in totalPayroll() and `getRole()` in toString() run the version belonging to the actual object.

**Why does each employee print the correct role?**

The array type Employee[] only says what kind of reference each slot holds. The object in the slot is still an HourlyEmployee, Intern and so on. Java decides which getRole() to run while the program is running, based on the object and not the reference type.

## Question 4: Abstraction

```
cd q4-abstraction
javac *.java
java NotificationTest
```

Output:

```
SMS to 0241234567: Class starts at 8am (GHS 0.05)
SMS to 0559876543: Reminder: the DCIT 201 lab has... (GHS 0.10)
Email to student@st.ug.edu.gh: Your results are now available... (GHS 0.00)
Push to tok_abc123456: Assignment due soon (GHS 0.00)
FAILED: invalid SMS recipient: 12345
FAILED: invalid Email recipient: student.ug.edu
FAILED: invalid Push recipient: tok_1
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-15 09:00
SMS to 0559876543 scheduled for 2027-01-15 09:00
Email to student@st.ug.edu.gh scheduled for 2027-01-15 09:00
```

**Trying new Notification(...)**

I added this line to main:

```java
Notification n = new Notification("0241234567", "Hi");
```

The compiler gave this error:

```
NotificationTest.java:5: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hi");
                         ^
1 error
```

Notification is abstract because it is incomplete: getChannel(), isValidRecipient() and getCost() have no body, so Java cannot make an object from it. Only the subclasses that fill in those methods can be created.

**Why an abstract class for Notification and an interface for Schedulable?**

All notifications share fields (recipient and message), a constructor and the send() method. An abstract class can hold all of these, so the code is written once. Scheduling is only an extra ability that some types have (SMS and email, but not push). An interface fits that, because a class can add it without changing its parent class.
