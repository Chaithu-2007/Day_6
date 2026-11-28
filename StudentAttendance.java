import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class StudentAttendance {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/college_db";
        String username = "root";
        String password = "Chaithu@Mysql2827";

        try {
            Connection con = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Connected to database");

            int choice;

            do {
                System.out.println("\n===== STUDENT ATTENDANCE MANAGEMENT =====");
                System.out.println("1. Insert Attendance");
                System.out.println("2. Display All Attendance Records");
                System.out.println("3. Search Attendance by Student ID");
                System.out.println("4. Calculate Attendance Percentage");
                System.out.println("5. Update Attendance After New Class");
                System.out.println("6. Display Students Below 75%");
                System.out.println("7. Display Students Above 90%");
                System.out.println("8. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.print("Enter Attendance ID: ");
                        int attendanceId = sc.nextInt();

                        System.out.print("Enter Student ID: ");
                        int studentId = sc.nextInt();

                        sc.nextLine();

                        System.out.print("Enter Student Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Total Classes: ");
                        int total = sc.nextInt();

                        System.out.print("Enter Attended Classes: ");
                        int attended = sc.nextInt();

                        if (total <= 0 || attended < 0 || attended > total) {
                            System.out.println("Invalid attendance details");
                            break;
                        }

                        double percentage =
                            (attended * 100.0) / total;

                        String insertQuery =
                            "INSERT INTO attendance VALUES (?, ?, ?, ?, ?, ?)";

                        PreparedStatement ps1 =
                            con.prepareStatement(insertQuery);

                        ps1.setInt(1, attendanceId);
                        ps1.setInt(2, studentId);
                        ps1.setString(3, name);
                        ps1.setInt(4, total);
                        ps1.setInt(5, attended);
                        ps1.setDouble(6, percentage);

                        int rows = ps1.executeUpdate();

                        if (rows > 0) {
                            System.out.println(
                                "Attendance inserted successfully"
                            );
                        }

                        ps1.close();
                        break;

                    case 2:
                        String selectQuery =
                            "SELECT * FROM attendance";

                        PreparedStatement ps2 =
                            con.prepareStatement(selectQuery);

                        ResultSet rs1 = ps2.executeQuery();

                        System.out.println("\nAll Attendance Records:");

                        while (rs1.next()) {
                            System.out.println(
                                rs1.getInt("attendance_id") + " " +
                                rs1.getInt("student_id") + " " +
                                rs1.getString("student_name") + " " +
                                rs1.getInt("total_classes") + " " +
                                rs1.getInt("attended_classes") + " " +
                                rs1.getDouble("attendance_percentage") + "%"
                            );
                        }

                        rs1.close();
                        ps2.close();
                        break;

                    case 3:
                        System.out.print("Enter Student ID: ");
                        int searchId = sc.nextInt();

                        String searchQuery =
                            "SELECT * FROM attendance WHERE student_id = ?";

                        PreparedStatement ps3 =
                            con.prepareStatement(searchQuery);

                        ps3.setInt(1, searchId);

                        ResultSet rs2 = ps3.executeQuery();

                        if (rs2.next()) {
                            System.out.println("\nStudent Attendance:");

                            System.out.println(
                                "Student ID: " +
                                rs2.getInt("student_id")
                            );

                            System.out.println(
                                "Student Name: " +
                                rs2.getString("student_name")
                            );

                            System.out.println(
                                "Total Classes: " +
                                rs2.getInt("total_classes")
                            );

                            System.out.println(
                                "Attended Classes: " +
                                rs2.getInt("attended_classes")
                            );

                            System.out.println(
                                "Attendance Percentage: " +
                                rs2.getDouble("attendance_percentage") + "%"
                            );
                        } else {
                            System.out.println("Student not found");
                        }

                        rs2.close();
                        ps3.close();
                        break;

                    case 4:
                        System.out.print("Enter Student ID: ");
                        int calculateId = sc.nextInt();

                        String calculateQuery =
                            "SELECT student_name, total_classes, " +
                            "attended_classes, " +
                            "(attended_classes * 100.0 / total_classes) " +
                            "AS percentage FROM attendance " +
                            "WHERE student_id = ?";

                        PreparedStatement ps4 =
                            con.prepareStatement(calculateQuery);

                        ps4.setInt(1, calculateId);

                        ResultSet rs3 = ps4.executeQuery();

                        if (rs3.next()) {
                            System.out.println(
                                "Student Name: " +
                                rs3.getString("student_name")
                            );

                            System.out.println(
                                "Attendance Percentage: " +
                                rs3.getDouble("percentage") + "%"
                            );
                        } else {
                            System.out.println("Student not found");
                        }

                        rs3.close();
                        ps4.close();
                        break;

                    case 5:
                        System.out.print("Enter Student ID: ");
                        int updateId = sc.nextInt();

                        System.out.print(
                            "Was the student present? (1 = Yes, 0 = No): "
                        );

                        int present = sc.nextInt();

                        if (present != 0 && present != 1) {
                            System.out.println("Enter 1 or 0");
                            break;
                        }

                        String updateQuery =
                            "UPDATE attendance SET " +
                            "total_classes = total_classes + 1, " +
                            "attended_classes = attended_classes + ?, " +
                            "attendance_percentage = " +
                            "((attended_classes + ?) * 100.0 / " +
                            "(total_classes + 1)) " +
                            "WHERE student_id = ?";

                        PreparedStatement ps5 =
                            con.prepareStatement(updateQuery);

                        ps5.setInt(1, present);
                        ps5.setInt(2, present);
                        ps5.setInt(3, updateId);

                        int updatedRows = ps5.executeUpdate();

                        if (updatedRows > 0) {
                            System.out.println(
                                "Attendance updated successfully"
                            );
                        } else {
                            System.out.println("Student not found");
                        }

                        ps5.close();
                        break;

                    case 6:
                        String belowQuery =
                            "SELECT * FROM attendance " +
                            "WHERE attendance_percentage < 75";

                        PreparedStatement ps6 =
                            con.prepareStatement(belowQuery);

                        ResultSet rs4 = ps6.executeQuery();

                        System.out.println(
                            "\nStudents Below 75% Attendance:"
                        );

                        boolean foundBelow = false;

                        while (rs4.next()) {
                            foundBelow = true;

                            System.out.println(
                                rs4.getInt("student_id") + " " +
                                rs4.getString("student_name") + " " +
                                rs4.getDouble("attendance_percentage") + "%"
                            );
                        }

                        if (!foundBelow) {
                            System.out.println("No students found");
                        }

                        rs4.close();
                        ps6.close();
                        break;

                    case 7:
                        String aboveQuery =
                            "SELECT * FROM attendance " +
                            "WHERE attendance_percentage > 90";

                        PreparedStatement ps7 =
                            con.prepareStatement(aboveQuery);

                        ResultSet rs5 = ps7.executeQuery();

                        System.out.println(
                            "\nStudents Above 90% Attendance:"
                        );

                        boolean foundAbove = false;

                        while (rs5.next()) {
                            foundAbove = true;

                            System.out.println(
                                rs5.getInt("student_id") + " " +
                                rs5.getString("student_name") + " " +
                                rs5.getDouble("attendance_percentage") + "%"
                            );
                        }

                        if (!foundAbove) {
                            System.out.println("No students found");
                        }

                        rs5.close();
                        ps7.close();
                        break;

                    case 8:
                        System.out.println("Exiting program...");
                        break;

                    default:
                        System.out.println("Invalid choice");
                }

            } while (choice != 8);

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}