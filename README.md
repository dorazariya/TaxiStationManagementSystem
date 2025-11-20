# Taxi Station Management System 🚕

A taxi station management system, including **driver and customer registration**, opening orders in real time, calculating ride costs by distance, and displaying a graphical interface in **Java Swing**.  
Developed as part of an **object-oriented programming course in Java** and used as my first portfolio project.

---

## 🔍 What's in the project

- **Driver and customer management**
- **Opening new orders in real time**
- **Calculating prices by distance**
- **Intuitive user interface** with order status display
- Simple **file-based storage** (no external database)
- Clear separation between **roles**: Super Manager, Manager, Customer

---

## 🧰 Tech Stack

- **Language:** Java (JDK 21)
- **GUI:** Swing (`JFrame`, `JDialog`, `JPanel`, menus, dialogs)
- **Data Structures:** `ArrayList`, `HashMap`, `Hashtable`
- **Persistence:** Text files in the `data/` folder
- **IDE:** Eclipse

---

## 🚀 How to Run

1. Clone or download this repository.
2. Open the project in **Eclipse** (or another Java IDE).
3. Make sure you use **JDK 21** (or compatible).
4. Set the main class to:

   ```text
   EX1.Portal
   ```

5. Run as **Java Application** – the *Taxi Portal* window will open.

---

## 📸 Screenshots

### 1. Login Portal
![Login Portal](data/login-portal.png)  
Simple login screen where you choose your role (Super Manager / Manager / Customer) and sign in.

### 2. Customer Portal
![Customer Portal](data/Customer-Portal.png)  
Customers can update their details and see all their past rides.

### 3. Manager Portal
![Manager Portal](data/Manager-portal.png)  
Managers create new orders, assign taxis and change taxis for existing rides (with validations).

### 4. Super Manager Portal
![Super Manager Portal](data/Super-Manager-Portal.png)  
Super Manager can view and manage all system data: customers, taxis, managers, stations and orders.

---

## 💡 What this project shows

- **Object-oriented design (OOP)** in Java (inheritance, polymorphism, collections)
- **Exception handling** in the business logic and GUI
- **Intelligent system architecture** connecting drivers, customers, taxis and orders
- Working with **files and collections** to manage data without a database
- Building a project that is **clean, readable and easy to run** for reviewers (GitHub & LinkedIn)

