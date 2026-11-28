
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class EmployeeDAO {

    public boolean addEmployee(Employee e) throws SQLException {

        String sql = "INSERT INTO employee " +
                "(name, email, department, salary) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, e.getName());
            ps.setString(2, e.getEmail());
            ps.setString(3, e.getDepartment());
            ps.setDouble(4, e.getSalary());

            return ps.executeUpdate() > 0;
        }
    }

    public void viewAllEmployees() throws SQLException {

        String sql = "SELECT * FROM employee";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {
                found = true;
                printEmployee(rs);
            }

            if (!found) {
                System.out.println("No employees found.");
            }
        }
    }
    public void searchEmployee(int id) throws SQLException {

        String sql = "SELECT * FROM employee WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    printEmployee(rs);
                } else {
                    System.out.println("Employee not found.");
                }
            }
        }
    }

    public boolean updateEmployee(Employee e) throws SQLException {

        String sql = "UPDATE employee SET name = ?, " +
                "email = ?, department = ? WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, e.getName());
            ps.setString(2, e.getEmail());
            ps.setString(3, e.getDepartment());
            ps.setInt(4, e.getId());

            return ps.executeUpdate() > 0;
        }
    }
    public boolean updateSalary(int id, double salary)
            throws SQLException {

        String sql = "UPDATE employee SET salary = ? WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, salary);
            ps.setInt(2, id);

            return ps.executeUpdate() > 0;
        }
    }

    public boolean deleteEmployee(int id) throws SQLException {

        String sql = "DELETE FROM employee WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }
    public void displayByDepartment(String department)
            throws SQLException {

        String sql = "SELECT * FROM employee WHERE department = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, department);

            try (ResultSet rs = ps.executeQuery()) {

                boolean found = false;

                while (rs.next()) {
                    found = true;
                    printEmployee(rs);
                }

                if (!found) {
                    System.out.println("No employees in this department.");
                }
            }
        }
    }
    public void displayHighestPaidEmployee() throws SQLException {

        String sql = "SELECT * FROM employee " +
                "WHERE salary = (SELECT MAX(salary) FROM employee)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                do {
                    printEmployee(rs);
                } while (rs.next());
            } else {
                System.out.println("No employees found.");
            }
        }
    }
    public void displayAverageSalary() throws SQLException {

        String sql = "SELECT AVG(salary) AS average_salary FROM employee";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                if (rs.getObject("average_salary") == null) {
                    System.out.println("No employee records found.");
                } else {
                    System.out.printf("Average Salary: %.2f%n",
                            rs.getDouble("average_salary"));
                }
            }
        }
    }
    private void printEmployee(ResultSet rs) throws SQLException {

        System.out.println(
                "ID: " + rs.getInt("id") +
                ", Name: " + rs.getString("name") +
                ", Email: " + rs.getString("email") +
                ", Department: " + rs.getString("department") +
                ", Salary: " + rs.getDouble("salary"));
    }
}
