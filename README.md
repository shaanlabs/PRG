# Student Record System (JDBC)

An interactive Java console application that connects to an Apache Derby database using JDBC, queries student records, and navigates through the returned records dynamically.

## Project Objective

> Create an interactive Java console application that queries a database and navigates the returned records dynamically.

## Team Members

- Pavithra (Jayanthi)
- Sameeksha
- Shaanif Ahmed
- Shreenidhi
- Shruthi N U
- Swasthik Jogi
- Thanmay R K
- Thrishal C
- Vaishnu
- Vishnu Kuniyil Santhosh
- Nihal

## Project Files

- `jdbcproject-main.zip` — Archive containing the Java source code and SQL setup script:
  - `StudentRecordSystem.java` — Main Java console application using JDBC.
  - `prgg.txt` — SQL script to create the `students` table and insert initial sample records.
  - `README.md` — Project title file.

---

## Database Setup (`prgg.txt`)

Before running the Java application, execute the SQL statements in `prgg.txt` on your Apache Derby database (`studentdb`):

```sql
CREATE TABLE students (
    id INT NOT NULL GENERATED ALWAYS AS IDENTITY
       (START WITH 1, INCREMENT BY 1),
    name VARCHAR(100),
    email VARCHAR(100),
    course VARCHAR(50),
    semester INT,
    PRIMARY KEY (id)
);

INSERT INTO students (name, email, course, semester)
VALUES ('Rahul', 'rahul@gmail.com', 'MCA', 1);

INSERT INTO students (name, email, course, semester)
VALUES ('Arun', 'arun@gmail.com', 'MCA', 2);

INSERT INTO students (name, email, course, semester)
VALUES ('Priya', 'priya@gmail.com', 'MCA', 3);
```

### SQL Script Explanation

- **`CREATE TABLE students`**: Creates the `students` table with five columns:
  - `id`: Auto-incrementing primary key starting at `1` and incrementing by `1` (`GENERATED ALWAYS AS IDENTITY`).
  - `name`: Student's name (up to 100 characters).
  - `email`: Student's email address (up to 100 characters).
  - `course`: Enrolled course name (up to 50 characters).
  - `semester`: Current semester number (`INT`).
- **`INSERT INTO students`**: Inserts three initial sample student records (`Rahul`, `Arun`, and `Priya`). Because `id` is auto-generated, it does not need to be specified in the `INSERT` statements.

---

## Code Explanation (`StudentRecordSystem.java`)

The application is defined in the `studentrecordsystem` package inside the `StudentRecordSystem` class.

### 1. Navigation State (`currentId`)

```java
static int currentId = 0;
```

- Tracks the `id` of the currently viewed student record so that **Next Record** and **Previous Record** navigation can move forward and backward dynamically across the database.

### 2. Displaying a Student (`displayStudent(ResultSet rs)`)

- Takes an active `ResultSet` positioned at a valid row and prints the student's `id`, `name`, `email`, `course`, and `semester` in a formatted block.

### 3. Dynamic Record Navigation

- **`nextRecord(Connection con)`**:
  - Executes `SELECT * FROM students WHERE id > ? ORDER BY id` using a `PreparedStatement` with `currentId` as the parameter.
  - If a matching row exists (`rs.next()`), updates `currentId` to that row's `id` and calls `displayStudent(rs)`. Otherwise, prints `"No next record found."`.
- **`previousRecord(Connection con)`**:
  - Executes `SELECT * FROM students WHERE id < ? ORDER BY id DESC` using a `PreparedStatement` with `currentId` as the parameter.
  - Fetches the closest preceding record in descending order, updates `currentId`, and displays it. If none exists, prints `"No previous record found."`.

### 4. Database Connection & Menu Loop (`main(String[] args)`)

1. **Driver & Connection**:
   - Loads the Apache Derby Network Client driver (`org.apache.derby.jdbc.ClientDriver`).
   - Connects to `jdbc:derby://localhost:1527/studentdb` using username `root` and password `root`.
2. **Interactive Console Menu** (`do-while` loop until option `7` is chosen):
   - **1. Display All Students**: Uses a `Statement` to run `SELECT * FROM students ORDER BY id` and loops through all rows, calling `displayStudent(rs)` for each. Prints `"No students found."` if the table is empty.
   - **2. Next Record**: Calls `nextRecord(con)` to move to the next student by `id`.
   - **3. Previous Record**: Calls `previousRecord(con)` to move to the previous student by `id`.
   - **4. Search Student**: Prompts for a student `id`, runs `SELECT * FROM students WHERE id = ?` with a `PreparedStatement`, and displays the record if found.
   - **5. Add Student**: Prompts for `name`, `email`, `course`, and `semester`, then inserts the new student using `INSERT INTO students(name,email,course,semester) VALUES(?,?,?,?)`.
   - **6. Delete Student**: Prompts for a student `id` and runs `DELETE FROM students WHERE id = ?`. If the deleted student was the currently selected one (`currentId == id`), resets `currentId` to `0`.
   - **7. Exit**: Exits the menu loop and prints `"Thank You!"`.
3. **Cleanup & Error Handling**:
   - Closes the database `Connection` and `Scanner` after exiting the loop.
   - Wraps database and input operations in a `try-catch` block to report any errors cleanly.

---

## How to Run

1. Start the **Apache Derby Network Server** on port `1527` and create/initialize the `studentdb` database using `prgg.txt`.
2. Ensure `derbyclient.jar` is included in your Java classpath.
3. Compile and run:

```bash
javac -d . StudentRecordSystem.java
java -cp ".;path/to/derbyclient.jar" studentrecordsystem.StudentRecordSystem
```
