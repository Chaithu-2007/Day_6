import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class EmployeeDepartmentReport {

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
                System.out.println("\n===== EMPLOYEE DEPARTMENT REPORT =====");
                System.out.println("1. Insert Employee");
                System.out.println("2. Display Employees by Department");
                System.out.println("3. Count Employees in Each Department");
                System.out.println("4. Calculate Average Salary");
                System.out.println("5. Display Employees Above Department Average");
                System.out.println("6. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.print("Enter Employee ID: ");
                        int id = sc.nextInt();

                        sc.nextLine();

                        System.out.print("Enter Employee Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Department: ");
                        String department = sc.nextLine();

                        System.out.print("Enter Salary: ");
                        double salary = sc.nextDouble();

                        String insertQuery =
                            "INSERT INTO employees VALUES (?, ?, ?, ?)";

                        PreparedStatement ps1 =
                            con.prepareStatement(insertQuery);

                        ps1.setInt(1, id);
                        ps1.setString(2, name);
                        ps1.setString(3, department);
                        ps1.setDouble(4, salary);

                        int rows = ps1.executeUpdate();

                        if (rows > 0) {
                            System.out.println(
                                "Employee inserted successfully"
                            );
                        }

                        ps1.close();
                        break;

                    case 2:
                        sc.nextLine();

                        System.out.print("Enter Department: ");
                        String dept = sc.nextLine();

                        String selectQuery =
                            "SELECT * FROM employees WHERE department = ?";

                        PreparedStatement ps2 =
                            con.prepareStatement(selectQuery);

                        ps2.setString(1, dept);

                        ResultSet rs1 = ps2.executeQuery();

                        boolean found = false;

                        System.out.println("\nEmployees in " + dept + ":");

                        while (rs1.next()) {
                            found = true;

                            System.out.println(
                                rs1.getInt("employee_id") + " " +
                                rs1.getString("employee_name") + " " +
                                rs1.getString("department") + " " +
                                rs1.getDouble("salary")
                            );
                        }

                        if (!found) {
                            System.out.println("No employees found");
                        }

                        rs1.close();
                        ps2.close();
                        break;

                    case 3:
                        String countQuery =
                            "SELECT department, COUNT(*) AS total " +
                            "FROM employees GROUP BY department";

                        PreparedStatement ps3 =
                            con.prepareStatement(countQuery);

                        ResultSet rs2 = ps3.executeQuery();

                        System.out.println("\nEmployee Count by Department:");

                        while (rs2.next()) {
                            System.out.println(
                                rs2.getString("department") + " : " +
                                rs2.getInt("total")
                            );
                        }

                        rs2.close();
                        ps3.close();
                        break;

                    case 4:
                        String avgQuery =
                            "SELECT AVG(salary) AS average_salary " +
                            "FROM employees";

                        PreparedStatement ps4 =
                            con.prepareStatement(avgQuery);

                        ResultSet rs3 = ps4.executeQuery();

                        if (rs3.next()) {
                            System.out.println(
                                "Average Salary: " +
                                rs3.getDouble("average_salary")
                            );
                        }

                        rs3.close();
                        ps4.close();
                        break;

                    case 5:
                        String aboveAvgQuery =
                            "SELECT * FROM employees e " +
                            "WHERE salary > (" +
                            "SELECT AVG(salary) FROM employees " +
                            "WHERE department = e.department)";

                        PreparedStatement ps5 =
                            con.prepareStatement(aboveAvgQuery);

                        ResultSet rs4 = ps5.executeQuery();

                        System.out.println(
                            "\nEmployees Above Department Average:"
                        );

                        while (rs4.next()) {
                            System.out.println(
                                rs4.getInt("employee_id") + " " +
                                rs4.getString("employee_name") + " " +
                                rs4.getString("department") + " " +
                                rs4.getDouble("salary")
                            );
                        }

                        rs4.close();
                        ps5.close();
                        break;

                    case 6:
                        System.out.println("Exiting program...");
                        break;

                    default:
                        System.out.println("Invalid choice");
                }

            } while (choice != 6);

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}