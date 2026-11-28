import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

class EmployeeManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/employee_db";
        String username = "root";
        String password = "Chaithu@Mysql2827";

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            System.out.println("Database Connected!");

            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Employee Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Designation: ");
            String designation = sc.nextLine();

            System.out.print("Enter Salary: ");
            double salary = sc.nextDouble();
            sc.nextLine();

            System.out.print("Enter Department: ");
            String department = sc.nextLine();

            String insertQuery ="INSERT INTO employees VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps =con.prepareStatement(insertQuery);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, designation);
            ps.setDouble(4, salary);
            ps.setString(5, department);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println(
                        "Employee inserted successfully!");
            }

            String selectQuery = "SELECT * FROM employees";

            PreparedStatement ps1 =con.prepareStatement(selectQuery);

            ResultSet rs = ps1.executeQuery();

            System.out.println("\n--- All Employees ---");

            while (rs.next()) {

                System.out.println(rs.getInt("employee_id") + " " +rs.getString("employee_name") + " " +rs.getString("designation") + " " +rs.getDouble("salary") + " " +rs.getString("department"));
            }

            System.out.print("\nEnter Employee ID to search: ");
            int searchId = sc.nextInt();

            String searchQuery ="SELECT employee_name, designation, salary " +"FROM employees WHERE employee_id = ?";

            PreparedStatement ps2 =con.prepareStatement(searchQuery);

            ps2.setInt(1, searchId);

            ResultSet rs2 = ps2.executeQuery();

            if (rs2.next()) {

                System.out.println("\n--- Employee Details ---");

                System.out.println("Employee Name: " +rs2.getString("employee_name"));

                System.out.println("Designation: " +rs2.getString("designation"));

                System.out.println("Salary: " +rs2.getDouble("salary"));

            } else {
                System.out.println("Employee ID does not exist!");
            }

            rs2.close();
            ps2.close();
            rs.close();
            ps1.close();
            ps.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}