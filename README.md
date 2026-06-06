# Railway Reservation System 🚆

A simple **Railway Reservation System** developed in **Java** using the **MVC (Model-View-Controller)** architecture.

This project demonstrates:

* Object-Oriented Programming (OOP)
* Java Collections
* MVC Design Pattern
* Ticket Booking & Cancellation Logic

---

# 📁 Project Structure

```bash
src/
│
├── controller/
│   └── controller.java
│
├── model/
│   ├── Passenger.java
│   ├── TicketBooking.java
│   └── TicketCancelling.java
│
├── view/
│   └── view.java
```

---

# 🏗️ MVC Architecture

## 1. Model Layer

Handles:

* Passenger data
* Ticket booking
* Ticket cancellation
* RAC & Waiting list management

### Classes

* `Passenger`
* `TicketBooking`
* `TicketCancelling`

---

## 2. View Layer

Handles:

* User input
* Display messages
* Menu interaction

### Class

* `view`

---

## 3. Controller Layer

Acts as a bridge between Model and View.

### Class

* `controller`

---

# ✨ Features

## ✅ Ticket Booking

* Book confirmed tickets
* RAC allocation
* Waiting list allocation

## ✅ Ticket Cancellation

* Cancel using Ticket ID
* RAC moves to Confirmed
* Waiting moves to RAC

## ✅ Display Operations

* Confirmed List
* RAC List
* Waiting List

---

# 🎫 Seat Allocation

| Berth  | Seat Numbers |
| ------ | ------------ |
| Upper  | 1, 4, 7...   |
| Middle | 2, 5, 8...   |
| Lower  | 3, 6, 9...   |

---

# 📦 Collections Used

| Collection  | Purpose           |
| ----------- | ----------------- |
| `ArrayList` | Confirmed Tickets |
| `Queue`     | RAC Tickets       |
| `Queue`     | Waiting List      |

---

# ⚙️ Ticket Limits

```java
berthLimit = 2
racLimit = 1
waitingListLimit = 1
```

---

# 🖥️ Menu

```text
1.Book
2.Cancel
3.Display
4.RAC
5.Wait
6.Exit
```

---

# 📌 Sample Output

```text
1.Book 2.Cancel 3.Display 4.RAC 5.Wait 6.Exit

Name:
John

Age:
25

Preference (U/M/L):
L

Booking Confirmed | ID: 1
```

---

# 🚀 How to Run

## Step 1

Clone the repository

```bash
git clone <repository-url>
```

## Step 2

Open the project in Eclipse / IntelliJ IDEA

## Step 3

Create a `Main.java`

```java
import controller.controller;
import view.view;

public class Main {
    public static void main(String[] args) {

        view v = new view();
        controller c = new controller(v);

        c.start();
    }
}
```

## Step 4

Run `Main.java`

---

# 🛠️ Technologies Used

* Java
* OOP
* Collections Framework
* MVC Architecture

---

# 📚 OOP Concepts Used

* Encapsulation
* Inheritance
* Abstraction
* Polymorphism

---

# 🔮 Future Enhancements

* Database Integration
* User Authentication
* GUI using JavaFX/Swing
* Multiple Train Support
* Dynamic Seat Allocation
* File Handling

---

# 👨‍💻 Author

Developed for practicing:

* Java Programming
* MVC Design Pattern
* Railway Reservation Logic

