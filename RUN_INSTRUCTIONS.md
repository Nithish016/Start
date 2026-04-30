# Running the Online Food Ordering System

Follow these detailed steps to get the project up and running on your system.

## 1. Start MySQL Server
*   **If you use XAMPP**: Open the XAMPP Control Panel and click **Start** next to MySQL.
*   **If you use MySQL Installer**: MySQL usually runs as a background service. You can check this by opening "Services" on Windows and looking for `MySQL80` or similar.

## 2. Initialize the Database
You need to create the database and tables before running the app.

### Option A: Using MySQL Workbench (Recommended)
1.  Open **MySQL Workbench**.
2.  Connect to your local instance.
3.  Go to `File` -> `Open SQL Script...`.
4.  Select `database/food_ordering.sql` from this project folder.
5.  Click the **Lightning Bolt icon** (Execute) to run the script.

### Option B: Using Command Line
1.  Open Command Prompt or PowerShell.
2.  Type: `mysql -u Nithish -p < "C:\Users\GUBBA NITHISH\Downloads\OnlineFoodOrderingSystem\database\food_ordering.sql"`
3.  Enter your password: `Nithish@123`

## 3. Add MySQL JDBC Driver
To connect Java to MySQL, you need the **MySQL Connector/J** JAR file.
1.  Download it from [MySQL Website](https://dev.mysql.com/downloads/connector/j/).
2.  In your IDE (VS Code, IntelliJ, or Eclipse):
    *   **VS Code**: Go to the "Java Projects" view -> "Referenced Libraries" -> Click `+` and select the JAR file.
    *   **IntelliJ**: File -> Project Structure -> Modules -> Dependencies -> `+` -> JARs or Directories.

## 4. Run the Application
1.  Navigate to `src/com/foodsystem/Main.java`.
2.  Right-click and select **Run** (or click the Play button in your IDE).
3.  The **Login Page** will appear.

### Test Credentials:
*   **Admin**: `admin` / `admin123`
*   **Customer**: `user1` / `1234`

---
**Note**: If you see a "Driver not found" error, ensure the MySQL Connector JAR is correctly added to your project's build path.
