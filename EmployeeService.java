
import java.sql.SQLException;

public class EmployeeService {

    private final EmployeeDAO dao = new EmployeeDAO();

    public void addEmployee(Employee e) throws SQLException {

        validateEmployee(e);

        if (dao.addEmployee(e)) {
            System.out.println("Employee added successfully.");
        }
    }

    public void viewAllEmployees() throws SQLException {
        dao.viewAllEmployees();
    }

    public void searchEmployee(int id) throws SQLException {
        dao.searchEmployee(id);
    }

    public void updateEmployee(Employee e) throws SQLException {

        validateEmployee(e);

        if (dao.updateEmployee(e)) {
            System.out.println("Employee details updated successfully.");
        } else {
            System.out.println("Employee not found.");
        }
    }

    public void updateSalary(int id, double salary)
            throws SQLException {

        if (salary < 0) {
            throw new IllegalArgumentException(
                    "Salary cannot be negative.");
        }

        if (dao.updateSalary(id, salary)) {
            System.out.println("Salary updated successfully.");
        } else {
            System.out.println("Employee not found.");
        }
    }

    public void deleteEmployee(int id) throws SQLException {

        if (dao.deleteEmployee(id)) {
            System.out.println("Employee deleted successfully.");
        } else {
            System.out.println("Employee not found.");
        }
    }

    public void displayByDepartment(String department)
            throws SQLException {

        if (department == null || department.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Department cannot be empty.");
        }

        dao.displayByDepartment(department);
    }

    public void displayHighestPaidEmployee() throws SQLException {
        dao.displayHighestPaidEmployee();
    }

    public void displayAverageSalary() throws SQLException {
        dao.displayAverageSalary();
    }

    private void validateEmployee(Employee e) {

        if (e.getName() == null || e.getName().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Employee name cannot be empty.");
        }

        if (e.getEmail() == null ||
                !e.getEmail().matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {

            throw new IllegalArgumentException(
                    "Enter a valid email address.");
        }

        if (e.getDepartment() == null ||
                e.getDepartment().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Department cannot be empty.");
        }

        if (e.getSalary() < 0) {
            throw new IllegalArgumentException(
                    "Salary cannot be negative.");
        }
    }
}
