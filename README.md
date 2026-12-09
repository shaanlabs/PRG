# Student Record System

A simple Java console app that connects to a database using JDBC and lets you view, search, add, delete, and move through student records.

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

## Files

- `jdbcproject-main.zip` — Zip file containing the project files:
  - `StudentRecordSystem.java` — Main Java program.
  - `prgg.txt` — SQL commands to create the table and add sample data.
  - `README.md` — Project title.

## Simple Code Explanation

### 1. Database Setup (`prgg.txt`)
- Creates a `students` table with `id`, `name`, `email`, `course`, and `semester`.
- `id` increases automatically (`1, 2, 3, ...`) for each new student.
- Adds 3 sample students (`Rahul`, `Arun`, and `Priya`).

### 2. Java Program (`StudentRecordSystem.java`)
- **Connects to Database**: Uses JDBC to connect to the Apache Derby database (`studentdb`).
- **Tracks Current Student**: Uses `currentId` to remember which student you are currently viewing.
- **Menu Options**:
  1. **Display All Students** — Shows every student in the table.
  2. **Next Record** — Shows the next student (`id > currentId`).
  3. **Previous Record** — Shows the previous student (`id < currentId`).
  4. **Search Student** — Finds a student by `id`.
  5. **Add Student** — Takes name, email, course, and semester from the user and saves it to the database.
  6. **Delete Student** — Removes a student by `id`.
  7. **Exit** — Closes the database connection and exits the program.
