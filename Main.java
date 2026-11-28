
import java.sql.SQLException;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final EmployeeService service = new EmployeeService();

    public static void main(String[] args) {

        boolean running = true;

        while (running) {

            System.out.println("\n========== EMPLOYEE MANAGEMENT SYSTEM ==========");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee Details");
            System.out.println("5. Update Employee Salary");
            System.out.println("6. Delete Employee");
            System.out.println("7. Display Employees by Department");
            System.out.println("8. Display Highest Paid Employee");
            System.out.println("9. Display Average Salary");
            System.out.println("10. Exit");
            System.out.print("Enter Your Choice: ");

            try {
                int choice = Integer.parseInt(sc.nextLine().trim());

                switch (choice) {

                    case 1:
                        addEmployee();
                        break;

                    case 2:
                        service.viewAllEmployees();
                        break;

                    case 3:
                        System.out.print("Enter Employee ID: ");
                        service.searchEmployee(readPositiveId());
                        break;

                    case 4:
                        updateEmployee();
                        break;

                    case 5:
                        updateSalary();
                        break;

                    case 6:
                        System.out.print("Enter Employee ID: ");
                        service.deleteEmployee(readPositiveId());
                        break;

                    case 7:
                        System.out.print("Enter Department: ");
                        String department = sc.nextLine().trim();
                        service.displayByDepartment(department);
                        break;

                    case 8:
                        service.displayHighestPaidEmployee();
                        break;

                    case 9:
                        service.displayAverageSalary();
                        break;

                    case 10:
                        running = false;
                        System.out.println("Exiting Employee Management System.");
                        break;

                    default:
                        System.out.println("Invalid choice. Enter 1 to 10.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter a valid number.");

            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());

            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            }
        }

        sc.close();
    }
    private static void addEmployee() throws SQLException {

        System.out.print("Enter Name: ");
        String name = sc.nextLine().trim();

        System.out.print("Enter Email: ");
        String email = sc.nextLine().trim();

        System.out.print("Enter Department: ");
        String department = sc.nextLine().trim();

        System.out.print("Enter Salary: ");
        double salary = readSalary();

        Employee e = new Employee(name, email, department, salary);

        service.addEmployee(e);
    }

    // Update Employee Details
    private static void updateEmployee() throws SQLException {

        System.out.print("Enter Employee ID: ");
        int id = readPositiveId();

        System.out.print("Enter New Name: ");
        String name = sc.nextLine().trim();

        System.out.print("Enter New Email: ");
        String email = sc.nextLine().trim();

        System.out.print("Enter New Department: ");
        String department = sc.nextLine().trim();

        System.out.print("Enter New Salary: ");
        double salary = readSalary();

        Employee e = new Employee(name, email, department, salary);
        e.setId(id);

        service.updateEmployee(e);
    }

    // Update Employee Salary
    private static void updateSalary() throws SQLException {

        System.out.print("Enter Employee ID: ");
        int id = readPositiveId();

        System.out.print("Enter New Salary: ");
        double salary = readSalary();

        service.updateSalary(id, salary);
    }

    // Read positive employee ID
    private static int readPositiveId() {

        int id = Integer.parseInt(sc.nextLine().trim());

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "Employee ID must be positive.");
        }

        return id;
    }

    // Read valid salary
    private static double readSalary() {

        double salary = Double.parseDouble(sc.nextLine().trim());

        if (!Double.isFinite(salary) || salary < 0) {
            throw new IllegalArgumentException(
                    "Enter a valid non-negative salary.");
        }

        return salary;
    }
}
