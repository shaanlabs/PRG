
package studentrecordsystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class StudentRecordSystem {

    // Stores the ID of the currently displayed student
    static int currentId = 0;

    // Displays one student record
    public static void displayStudent(ResultSet rs) throws Exception {
        System.out.println("\n--------------------------");
        System.out.println("ID: " + rs.getInt("id"));
        System.out.println("Name: " + rs.getString("name"));
        System.out.println("Email: " + rs.getString("email"));
        System.out.println("Course: " + rs.getString("course"));
        System.out.println("Semester: " + rs.getInt("semester"));
        System.out.println("--------------------------");
    }

    // Displays the next student
    public static void nextRecord(Connection con) throws Exception {

        PreparedStatement ps = con.prepareStatement(
            "SELECT * FROM students WHERE id > ? ORDER BY id"
        );

        ps.setInt(1, currentId);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            currentId = rs.getInt("id");
            displayStudent(rs);
        } else {
            System.out.println("No next record found.");
        }

        rs.close();
        ps.close();
    }

    // Displays the previous student
    public static void previousRecord(Connection con) throws Exception {

        PreparedStatement ps = con.prepareStatement(
            "SELECT * FROM students WHERE id < ? ORDER BY id DESC"
        );

        ps.setInt(1, currentId);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            currentId = rs.getInt("id");
            displayStudent(rs);
        } else {
            System.out.println("No previous record found.");
        }

        rs.close();
        ps.close();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            // Connect to Apache Derby
            Class.forName("org.apache.derby.jdbc.ClientDriver");

            Connection con = DriverManager.getConnection(
                "jdbc:derby://localhost:1527/studentdb",
                "root",
                "root"
            );

            System.out.println("Database Connected Successfully!");

            int choice;

            do {
                System.out.println("\n==============================");
                System.out.println("     STUDENT RECORD SYSTEM");
                System.out.println("==============================");
                System.out.println("1. Display All Students");
                System.out.println("2. Next Record");
                System.out.println("3. Previous Record");
                System.out.println("4. Search Student");
                System.out.println("5. Add Student");
                System.out.println("6. Delete Student");
                System.out.println("7. Exit");
                System.out.println("==============================");

                System.out.print("Enter Choice: ");
                choice = sc.nextInt();

                switch (choice) {

                   case 1: {
    Statement st = con.createStatement();

    ResultSet rs = st.executeQuery(
        "SELECT * FROM students ORDER BY id"
    );

    boolean found = false;

    while (rs.next()) {
        found = true;
        displayStudent(rs);
    }

    if (!found) {
        System.out.println("No students found.");
    }

    rs.close();
    st.close();
    break;
}

                    case 2: {
                        nextRecord(con);
                        break;
                    }

                    case 3: {
                        previousRecord(con);
                        break;
                    }

                    case 4: {
                        System.out.print("Enter Student ID: ");
                        int id = sc.nextInt();

                        PreparedStatement ps = con.prepareStatement(
                            "SELECT * FROM students WHERE id = ?"
                        );

                        ps.setInt(1, id);

                        ResultSet rs = ps.executeQuery();

                        if (rs.next()) {
                            displayStudent(rs);
                        } else {
                            System.out.println("Student Not Found!");
                        }

                        rs.close();
                        ps.close();
                        break;
                    }

                    case 5: {
                        sc.nextLine();

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Email: ");
                        String email = sc.nextLine();

                        System.out.print("Enter Course: ");
                        String course = sc.nextLine();

                        System.out.print("Enter Semester: ");
                        int semester = sc.nextInt();

                        PreparedStatement ps = con.prepareStatement(
                            "INSERT INTO students(name,email,course,semester) VALUES(?,?,?,?)"
                        );

                        ps.setString(1, name);
                        ps.setString(2, email);
                        ps.setString(3, course);
                        ps.setInt(4, semester);

                        ps.executeUpdate();

                        System.out.println("Student Added Successfully!");

                        ps.close();
                        break;
                    }

                    case 6: {
                        System.out.print("Enter Student ID to Delete: ");
                        int id = sc.nextInt();

                        PreparedStatement ps = con.prepareStatement(
                            "DELETE FROM students WHERE id = ?"
                        );

                        ps.setInt(1, id);

                        int result = ps.executeUpdate();

                        if (result > 0) {
                            System.out.println("Student Deleted!");

                            if (currentId == id) {
                                currentId = 0;
                            }
                        } else {
                            System.out.println("Student Not Found!");
                        }

                        ps.close();
                        break;
                    }

                    case 7: {
                        System.out.println("Thank You!");
                        break;
                    }

                    default: {
                        System.out.println("Invalid Choice!");
                    }
                }

            } while (choice != 7);

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
