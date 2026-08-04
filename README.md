# 🚆 Railway Seat Availability and Booking System

## 📖 Overview

The **Railway Seat Availability and Booking System** is a Java console-based application that simulates a basic railway reservation system. The application allows users to check seat availability, book seats, display seat status, and view train information through an interactive menu-driven interface.

This project demonstrates the implementation of core **Object-Oriented Programming (OOP)** concepts in Java, making it suitable for academic learning and beginner-level Java development.

---

## ✨ Features

- 🔍 Check seat availability in real time
- 🎟️ Book available seats
- 📊 Display booked and available seat status
- 🚆 Display train information
- 📋 Interactive menu-driven console application
- ⚡ Lightweight and easy to use

---

## 🛠️ Technologies Used

- ☕ Java
- 💻 Object-Oriented Programming (OOP)
- 📝 Java Scanner
- 🖥️ Console Application

---

## 🎯 OOP Concepts Implemented

| Concept | Description |
|---------|-------------|
| 🔹 Abstraction | Implemented using the `TrainBase` abstract class. |
| 🔹 Inheritance | `Train` extends the `TrainBase` class. |
| 🔹 Interface | `SeatService` defines seat-related operations. |
| 🔹 Encapsulation | Train data is protected using private variables with getters and setters. |
| 🔹 Polymorphism | Interface methods are implemented in the `Train` class. |

---

## 📂 Project Structure

> **Current Project Structure**

```text
Railway-Seat-Availability-System/
│
├── SeatAvailabilityCheck.java
└── README.md
```

---

## ▶️ How to Run

1. Clone the repository.

```bash
git clone https://github.com/your-username/Railway-Seat-Availability-System.git
```

2. Open the project in your preferred Java IDE (IntelliJ IDEA, Eclipse, NetBeans, or VS Code).

3. Compile and run the project.

4. Use the menu options to:
   - Check seat availability
   - Book seats
   - Display seat status
   - Display train information

---

## 📷 Sample Output

```text
===== Real-Time Railway Menu =====

1. Check Seat Availability
2. Book Seats
3. Display Seat Status
4. Display Train Info
5. Exit

Enter your choice: 1
Enter number of seats to check: 5
Seats are available.

===== Real-Time Railway Menu =====

1. Check Seat Availability
2. Book Seats
3. Display Seat Status
4. Display Train Info
5. Exit

Enter your choice: 2
Enter number of seats to book: 5
5 seats booked successfully on Express 101.

===== Real-Time Railway Menu =====

1. Check Seat Availability
2. Book Seats
3. Display Seat Status
4. Display Train Info
5. Exit

Enter your choice: 3

Train: Express 101
Total Seats: 100
Booked Seats: 5
Available Seats: 95
```

## 👨‍💻 Author

Developed as a Java Object-Oriented Programming (OOP) project to demonstrate abstraction, inheritance, interfaces, encapsulation, and polymorphism through a simple railway seat reservation system.

⭐ If you found this project useful, consider giving it a **Star** on GitHub!
