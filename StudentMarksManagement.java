import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

class StudentMarksManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/college";
        String username = "root";
        String password = "Chaithu@Mysql2827";

        try {
            Connection con = DriverManager.getConnection(
                    url, username, password);

            System.out.println("Database connected successfully!");

            int choice = 0;

            while (choice != 8) {

                System.out.println("\n===== STUDENT MARKS MANAGEMENT =====");
                System.out.println("1. Insert Student Marks");
                System.out.println("2. Display All Marks");
                System.out.println("3. Search by Student ID");
                System.out.println("4. Display Marks Above 80");
                System.out.println("5. Display Failed Students");
                System.out.println("6. Update Student Marks");
                System.out.println("7. Display Highest Marks");
                System.out.println("8. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                if (choice == 1) {
                    insertMarks(con, sc);
                } else if (choice == 2) {
                    displayAllMarks(con);
                } else if (choice == 3) {
                    searchByStudentId(con, sc);
                } else if (choice == 4) {
                    displayAbove80(con);
                } else if (choice == 5) {
                    displayFailedStudents(con);
                } else if (choice == 6) {
                    updateMarks(con, sc);
                } else if (choice == 7) {
                    displayHighestMarks(con);
                } else if (choice == 8) {
                    System.out.println("Exiting program...");
                } else {
                    System.out.println("Invalid choice!");
                }
            }

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    // 1. Insert student marks
    static void insertMarks(Connection con, Scanner sc)
            throws Exception {

        System.out.print("Enter mark ID: ");
        int markId = sc.nextInt();

        System.out.print("Enter student ID: ");
        int studentId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter subject: ");
        String subject = sc.nextLine();

        System.out.print("Enter marks: ");
        int marks = sc.nextInt();
        sc.nextLine();

        String result = marks >= 35 ? "Pass" : "Fail";

        String sql = "INSERT INTO student_marks "
                + "VALUES (?, ?, ?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, markId);
        ps.setInt(2, studentId);
        ps.setString(3, subject);
        ps.setInt(4, marks);
        ps.setString(5, result);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Marks inserted successfully!");
        }

        ps.close();
    }

    // 2. Display all student marks
    static void displayAllMarks(Connection con)
            throws Exception {

        PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM student_marks");

        ResultSet rs = ps.executeQuery();

        boolean found = false;

        while (rs.next()) {
            displayStudent(rs);
            found = true;
        }

        if (!found) {
            System.out.println("No student marks found.");
        }

        rs.close();
        ps.close();
    }

    // 3. Search marks using student ID
    static void searchByStudentId(Connection con, Scanner sc)
            throws Exception {

        System.out.print("Enter student ID: ");
        int id = sc.nextInt();

        PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM student_marks WHERE student_id = ?");

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        boolean found = false;

        while (rs.next()) {
            displayStudent(rs);
            found = true;
        }

        if (!found) {
            System.out.println("No marks found for this student.");
        }

        rs.close();
        ps.close();
    }

    // 4. Display students who scored above 80
    static void displayAbove80(Connection con)
            throws Exception {

        PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM student_marks WHERE marks > 80");

        ResultSet rs = ps.executeQuery();

        boolean found = false;

        while (rs.next()) {
            displayStudent(rs);
            found = true;
        }

        if (!found) {
            System.out.println("No students scored above 80.");
        }

        rs.close();
        ps.close();
    }

    // 5. Display failed students
    static void displayFailedStudents(Connection con)
            throws Exception {

        PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM student_marks WHERE marks < 35");

        ResultSet rs = ps.executeQuery();

        boolean found = false;

        while (rs.next()) {
            displayStudent(rs);
            found = true;
        }

        if (!found) {
            System.out.println("No failed students found.");
        }

        rs.close();
        ps.close();
    }

    // 6. Update marks for a particular student
    static void updateMarks(Connection con, Scanner sc)
            throws Exception {

        System.out.print("Enter student ID: ");
        int studentId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter subject: ");
        String subject = sc.nextLine();

        System.out.print("Enter new marks: ");
        int marks = sc.nextInt();

        String result = marks >= 35 ? "Pass" : "Fail";

        String sql = "UPDATE student_marks "
                + "SET marks = ?, result = ? "
                + "WHERE student_id = ? AND subject = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, marks);
        ps.setString(2, result);
        ps.setInt(3, studentId);
        ps.setString(4, subject);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Marks updated successfully!");
        } else {
            System.out.println("No student marks found.");
        }

        ps.close();
    }

    // 7. Display highest marks
    static void displayHighestMarks(Connection con)
            throws Exception {

        PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM student_marks "
                + "WHERE marks = (SELECT MAX(marks) "
                + "FROM student_marks)");

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("Highest Marks:");

            do {
                displayStudent(rs);
            } while (rs.next());

        } else {
            System.out.println("No student marks found.");
        }

        rs.close();
        ps.close();
    }

    // Display student details
    static void displayStudent(ResultSet rs)
            throws Exception {

        System.out.println("\nMark ID: "
                + rs.getInt("mark_id"));

        System.out.println("Student ID: "
                + rs.getInt("student_id"));

        System.out.println("Subject: "
                + rs.getString("subject"));

        System.out.println("Marks: "
                + rs.getInt("marks"));

        System.out.println("Result: "
                + rs.getString("result"));

        System.out.println("----------------------");
    }
}