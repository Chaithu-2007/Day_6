import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

class EmployeeSalaryUpdate {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/company_db";
        String username = "root";
        String password = "Chaithu@mysql2827";

        try {
            Connection con = DriverManager.getConnection(
                    url, username, password);

            System.out.println("Database connected successfully!");

            String create = "CREATE TABLE IF NOT EXISTS employees ("
                    + "employee_id INT PRIMARY KEY, "
                    + "employee_name VARCHAR(100), "
                    + "designation VARCHAR(100), "
                    + "salary DOUBLE)";

            PreparedStatement ps = con.prepareStatement(create);
            ps.executeUpdate();
            ps.close();

            String insert = "INSERT IGNORE INTO employees VALUES "
                    + "(1, 'Ravi', 'Manager', 50000), "
                    + "(2, 'Priya', 'Developer', 40000), "
                    + "(3, 'Rahul', 'Tester', 35000), "
                    + "(4, 'Sneha', 'HR', 45000), "
                    + "(5, 'Kiran', 'Accountant', 30000)";

            ps = con.prepareStatement(insert);
            ps.executeUpdate();
            ps.close();

            System.out.println("\nAll Employee Details:");
            displayEmployees(con);

            System.out.print("\nEnter employee ID: ");
            int id = sc.nextInt();

            System.out.print("Enter new salary: ");
            double salary = sc.nextDouble();

            String update = "UPDATE employees SET salary = ? "
                    + "WHERE employee_id = ?";

            ps = con.prepareStatement(update);

            ps.setDouble(1, salary);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Salary updated successfully!");

                System.out.println("\nUpdated Employee Details:");

                String sql = "SELECT * FROM employees "
                        + "WHERE employee_id = ?";

                PreparedStatement ps1 = con.prepareStatement(sql);
                ps1.setInt(1, id);

                ResultSet rs = ps1.executeQuery();

                while (rs.next()) {
                    displayEmployee(rs);
                }

                rs.close();
                ps1.close();

            } else {
                System.out.println("Employee ID does not exist.");
            }

            ps.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    static void displayEmployees(Connection con) throws Exception {

        PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM employees");

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            displayEmployee(rs);
        }

        rs.close();
        ps.close();
    }

    static void displayEmployee(ResultSet rs) throws Exception {

        System.out.println("\nEmployee ID: "
                + rs.getInt("employee_id"));

        System.out.println("Name: "
                + rs.getString("employee_name"));

        System.out.println("Designation: "
                + rs.getString("designation"));

        System.out.println("Salary: "
                + rs.getDouble("salary"));

        System.out.println("----------------------");
    }
}