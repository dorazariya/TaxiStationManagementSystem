# Taxi Station Management System 🚕  

Java desktop application for managing a small taxi station: customers, taxis, orders and station managers.  
This is my **first portfolio project**, originally built as a university assignment.

---

## 🎯 Project Overview

The system simulates a real taxi company and includes:

- **Login portal** with 3 roles:
  - **Super Manager** – full control of the system data
  - **Manager** – manages taxis and orders in their responsibility
  - **Customer** – updates personal details and views past orders
- **Data model** for:
  - Customers, taxis (regular, express, inter-city), orders, managers and stations
- **Desktop GUI** built with Java Swing:
  - Separate windows (portals) for each role
  - Simple menus and forms for common actions

---

## ✨ Main Features

### 👤 Customer Portal
- Login by customer code  
- Update **phone**, **address**, or both  
- View **all personal orders** in a scrollable window  
- See **taxi details** for a specific ride  

### 👔 Manager Portal
- Login by manager ID  
- **Add new order** for a customer with a selected taxi and date/time  
- **Change taxi in an existing order**, with validation:
  - Taxi must belong to this manager  
  - Taxi must be available  
  - Taxi type must match the requested option (Express / InterCity)

### 🛠️ Super Manager (Admin) Portal
- Login with admin username & password (from file)  
- Manage system data:
  - Managers, taxis, stations, customers, and orders  
- View different summaries and tables to understand the system activity  

---

## 🧰 Tech Stack

- **Language:** Java (Java 21)
- **GUI:** Swing (`JFrame`, `JDialog`, `JPanel`, menus, dialogs, etc.)
- **Paradigm:** Object-Oriented Programming (inheritance, polymorphism)
- **Data Structures:** `ArrayList`, `HashMap`, `Hashtable`
- **Persistence:** Text files in the `data/` folder  
- **IDE:** Eclipse (project already configured)

---

## 🚀 How to Run

1. **Clone or download** this repository.
2. Open the project in **Eclipse** (or IntelliJ/other Java IDE).
3. Make sure you are using **JDK 21** (or compatible).
4. Check that the folder structure looks like this:

   ```
   EX1_211767330_322836909/
     src/EX1/...
     data/...
   ```

5. Set the main class to:

   ```text
   EX1.Portal
   ```

6. Run the application as a **Java Application**.  
7. A window called **"Taxi Portal"** will open with:
   - Username field  
   - Password field  
   - Role choice (Super Manager / Manager / Customer)  

> Note: Login data for super managers and system managers is loaded from the files in the `data/` folder.

---

## 📸 Screenshots (to add later)

You can add screenshots here after you take them:

```markdown
![Login Portal](docs/login-portal.png)
![Customer Portal](docs/customer-portal.png)
![Manager Portal](docs/manager-portal.png)
```

---

## 📚 What I Learned

- Designing a **full object-oriented model** for a real-world system (taxis, orders, managers, customers)
- Building a **desktop GUI** in Java Swing
- Working with **collections** (`ArrayList`, `HashMap`, `Hashtable`) to connect entities
- Validating user input and showing **error messages** to the user
- Using **files** to store and read data (simple persistence)
- Structuring a project so it can be shared on **GitHub** and **LinkedIn**

---

## 🔮 Ideas for Future Improvements

- Replace file-based storage with a **real database** (MySQL / PostgreSQL)
- Add **filter & search** for orders and taxis
- Improve UI design and responsiveness
- Add **unit tests** for the service layer
- Export reports (for example: monthly income, busiest station, etc.)

---

## 🔗 Short LinkedIn Description (you can copy-paste)

> Java desktop application that simulates a taxi station management system with customers, managers and an admin portal.  
> Built with Java 21 and Swing, it includes login by role, order management, customer updates and simple data persistence using text files.  
> This is my first portfolio project and showcases my skills in OOP, GUI programming and basic data management.
