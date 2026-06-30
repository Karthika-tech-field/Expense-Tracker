# Expense Tracker Web Application (Java Full Stack)

A beginner-friendly, full-stack Expense Tracker built with **Servlets, JSP, JDBC, MySQL**,
and a **Bootstrap 5** frontend. Built as a college mini project.

---

## Features

- User Registration & Login (with session management)
- Dashboard with colorful summary cards (Income, Expense, Balance)
- Add / Edit / Delete / View Income (with categories)
- Add / Edit / Delete / View Expense (with categories)
- Reports: totals, monthly summary, highest/lowest expense, recent transactions
- Search by keyword/category/date, and quick filters (Today / This Week / This Month)
- Profile editing and password change
- Responsive sidebar + top navbar, mobile-friendly UI
- Secure: Prepared Statements (no SQL injection), session-based auth, logout protection

---

## Technology Stack

| Layer    | Technology                          |
|----------|--------------------------------------|
| Frontend | HTML5, CSS3, JavaScript, Bootstrap 5 |
| Backend  | Java, Servlets, JSP, JDBC            |
| Database | MySQL                                |
| Server   | Apache Tomcat 10                     |
| IDE      | Eclipse IDE (Dynamic Web Project)    |

> **Note:** Tomcat 10 uses the **Jakarta EE** namespace (`jakarta.servlet.*`) in newer
> releases, but many Eclipse "Dynamic Web Project" templates and the widely-used
> `javax.servlet` API (as used in this project) still work with **Tomcat 9**.
> If you are using Tomcat 10.1+, either (a) use Tomcat 9 for simplicity, or
> (b) change all `javax.servlet` imports to `jakarta.servlet` in the `src/controller`
> files and use a Jakarta-compatible MySQL connector.

---

## Folder Structure

```
ExpenseTracker/
│
├── src
│   ├── controller        --> Servlets (Login, Register, Income, Expense, Dashboard, Reports, Profile, Logout, AuthFilter)
│   ├── dao                --> Data Access Objects (UserDAO, IncomeDAO, ExpenseDAO)
│   ├── model               --> POJOs (User, Income, Expense)
│   ├── util                 --> Utilities (DBConnection, ValidationUtil)
│
├── WebContent
│   ├── css                  --> style.css
│   ├── js                    --> validation.js
│   ├── images                 --> (place any images here)
│   ├── jsp                     --> All JSP pages
│   ├── WEB-INF/web.xml          --> Deployment descriptor
│   └── index.html                --> Home page
│
├── database
│   └── expense_tracker.sql        --> Full SQL script with sample data
│
└── README.md
```

---

## Setup Instructions (Eclipse + Tomcat + MySQL)

### Step 1: Install Prerequisites
1. **JDK 11 or higher** — [Download](https://adoptium.net/)
2. **Eclipse IDE for Enterprise Java and Web Developers**
3. **Apache Tomcat 9 or 10**
4. **MySQL Server** (with MySQL Workbench, optional)
5. **MySQL Connector/J** (JDBC driver JAR) — download `mysql-connector-j-8.x.x.jar`

### Step 2: Create the Database
1. Open MySQL Workbench or the MySQL command line.
2. Run the script located at `database/expense_tracker.sql`:
   ```bash
   mysql -u root -p < database/expense_tracker.sql
   ```
   This creates the `expense_tracker` database, all 3 tables (`users`, `income`,
   `expense`), foreign keys, indexes, and inserts sample data.

3. Sample login (after running the SQL script):
   - Username: `rahul`
   - Password: `password123`

### Step 3: Import Project into Eclipse
1. Open Eclipse → `File` → `New` → `Dynamic Web Project`
2. Name it `ExpenseTracker`, set **Target Runtime** to your installed Tomcat version.
3. Copy the `src` folder contents into your project's `src` folder.
4. Copy the `WebContent` folder contents into your project's `WebContent` folder
   (Eclipse may name it `WebContent` or `webapp` depending on the project facet —
   place files accordingly).

### Step 4: Add the MySQL JDBC Driver
1. Download `mysql-connector-j-8.x.x.jar` from the official MySQL site.
2. Copy it into `WebContent/WEB-INF/lib/`.
3. Right-click the project → `Build Path` → `Configure Build Path` → `Libraries`
   → `Add JARs` → select the driver JAR (if not auto-detected).

### Step 5: Configure Database Credentials
Open `src/util/DBConnection.java` and update if needed:
```java
private static final String DB_URL      = "jdbc:mysql://localhost:3306/expense_tracker";
private static final String DB_USER     = "root";
private static final String DB_PASSWORD = "";   // your MySQL password
```

### Step 6: Run on Tomcat
1. Right-click the project → `Run As` → `Run on Server`
2. Select your configured Tomcat server → `Finish`
3. Open a browser to: `http://localhost:8080/ExpenseTracker/`

---

## Pages / URL Reference

| Page              | URL                                  |
|--------------------|----------------------------------------|
| Home               | `/index.html`                          |
| Register           | `/jsp/register.jsp` (POST to `/register`) |
| Login              | `/jsp/login.jsp` (POST to `/login`)    |
| Dashboard          | `/dashboard`                           |
| Add Income         | `/jsp/addIncome.jsp` (POST to `/income`) |
| Income List        | `/income?action=list`                  |
| Edit Income        | `/jsp/editIncome.jsp?id={id}`          |
| Add Expense        | `/jsp/addExpense.jsp` (POST to `/expense`) |
| Expense List       | `/expense?action=list`                 |
| Edit Expense       | `/jsp/editExpense.jsp?id={id}`         |
| Reports            | `/reports`                             |
| Profile            | `/jsp/profile.jsp` (POST to `/profile`) |
| Change Password    | `/jsp/changePassword.jsp`              |
| Logout             | `/logout`                              |

---

## Security Notes

- All SQL queries use **PreparedStatement** (prevents SQL injection).
- Session management via `HttpSession`; protected pages are guarded by `AuthFilter`.
- Logout invalidates the session (`session.invalidate()`).
- Server-side validation in every Servlet, in addition to client-side JS validation.
- Each DAO method that modifies/deletes data checks `user_id` ownership, so users
  cannot edit or delete another user's records.

> **Production note:** This project stores passwords in plain text for simplicity
> as a learning project. In a real application, always hash passwords (e.g., with
> BCrypt) before storing them.

---

## Database Schema Summary

**users** — `user_id` (PK, auto-increment), `full_name`, `email` (unique),
`mobile`, `username` (unique), `password`, `created_at`

**income** — `income_id` (PK, auto-increment), `user_id` (FK → users), `title`,
`category`, `amount`, `income_date`, `description`, `created_at`

**expense** — `expense_id` (PK, auto-increment), `user_id` (FK → users), `title`,
`category`, `amount`, `expense_date`, `description`, `created_at`

Indexes are added on `user_id` and date columns in both `income` and `expense`
tables for faster query performance.

---

## Credits

Built as a beginner-friendly Java Full Stack college mini project, demonstrating
Servlets, JSP, JDBC, MySQL, and responsive Bootstrap UI design with full CRUD
operations, authentication, and reporting.
