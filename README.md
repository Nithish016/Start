# Online Food Ordering System

A complete Java-based Online Food Ordering System built using Object-Oriented Programming (OOP) concepts, Swing GUI, and MySQL Database.

## 🚀 Features
- **Authentication**: Secure login for Admins and Customers.
- **Admin Panel**: Manage menu items (Add/Delete) and track order statuses.
- **Customer Panel**: Browse menu, place orders, and track order status in real-time.
- **OOP Principles**: Implemented using Abstraction, Inheritance, and Encapsulation.

## 🛠️ Technologies Used
- **Java** (JDK 22+)
- **Swing** (for GUI)
- **MySQL** (for Database)
- **JDBC** (for Connectivity)

## 🔑 Login Credentials
Use these credentials to test the system:

| Role     | Username | Password |
|----------|----------|----------|
| **Admin**    | `admin`  | `admin123` |
| **Customer** | `user1`  | `1234`     |

## ⚙️ Setup Instructions
1.  **Database**: Create a database named `food_ordering` and run the script provided in `database/food_ordering.sql`.
2.  **Configuration**: Update `src/com/foodsystem/database/DBConnection.java` with your MySQL `root` password.
3.  **Driver**: Add the `mysql-connector-j-x.x.x.jar` to your project libraries.
4.  **Run**: Launch the application from `src/com/foodsystem/Main.java`.

---
**Developed by: Gubba Nithish**