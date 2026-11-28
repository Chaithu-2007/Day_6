import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

class CustomerManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String url = "jdbc:mysql://localhost:3306/customer_db";
        String username = "root";
        String password = "Chaithu@Mysql2827";
        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Database connected successfully!");
            int choice = 0;
            while (choice != 6) {
                System.out.println("\n1. Register Customer");
                System.out.println("2. Display All Customers");
                System.out.println("3. Search by ID");
                System.out.println("4. Search by Phone");
                System.out.println("5. Display by City");
                System.out.println("6. Exit");
                System.out.print("Enter your choice: ");
                choice = sc.nextInt();
                sc.nextLine();
                if (choice == 1) {
                    registerCustomer(con, sc);
                } else if (choice == 2) {
                    displayAllCustomers(con);
                } else if (choice == 3) {
                    searchById(con, sc);
                } else if (choice == 4) {
                    searchByPhone(con, sc);
                } else if (choice == 5) {
                    displayByCity(con, sc);
                } else if (choice == 6) {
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
    static void registerCustomer(Connection con, Scanner sc)
            throws Exception {

        System.out.print("Enter customer name: ");
        String name = sc.nextLine();
        System.out.print("Enter email: ");
        String email = sc.nextLine();
        System.out.print("Enter phone: ");
        String phone = sc.nextLine();
        System.out.print("Enter city: ");
        String city = sc.nextLine();
        String sql = "INSERT INTO customers "+ "(customer_name, email, phone, city) "+ "VALUES (?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, name);
        ps.setString(2, email);
        ps.setString(3, phone);
        ps.setString(4, city);
        int rows = ps.executeUpdate();
        if (rows > 0) {
            System.out.println("Customer registered successfully!");
        } else {
            System.out.println("Registration failed.");
        }
        ps.close();
    }
    static void displayAllCustomers(Connection con)
            throws Exception {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM customers");
            ResultSet rs = ps.executeQuery();
            boolean found = false;
            while (rs.next()) {
            displayCustomer(rs);
            found = true;
        }
        if (!found) {
            System.out.println("No customers found.");
        }
        rs.close();
        ps.close();
    }

    static void searchById(Connection con, Scanner sc)
            throws Exception {

        System.out.print("Enter customer ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        PreparedStatement ps = con.prepareStatement("SELECT * FROM customers WHERE customer_id = ?");

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            displayCustomer(rs);
        } else {
            System.out.println("No customer found.");
        }

        rs.close();
        ps.close();
    }

    static void searchByPhone(Connection con, Scanner sc)
            throws Exception {

        System.out.print("Enter phone number: ");
        String phone = sc.nextLine();

        PreparedStatement ps = con.prepareStatement("SELECT * FROM customers WHERE phone = ?");

        ps.setString(1, phone);

        ResultSet rs = ps.executeQuery();

        boolean found = false;
        while (rs.next()) {
            displayCustomer(rs);
            found = true;
        }
        if (!found) {
            System.out.println("No customer found.");
        }
        rs.close();
        ps.close();
    }
    static void displayByCity(Connection con, Scanner sc)
            throws Exception {
                System.out.print("Enter city: ");
                String city = sc.nextLine();
                PreparedStatement ps = con.prepareStatement("SELECT * FROM customers WHERE city = ?");
                ps.setString(1, city);
                ResultSet rs = ps.executeQuery();
                boolean found = false;
                while (rs.next()) {
                    displayCustomer(rs);
                    found = true;
        }

        if (!found) {
            System.out.println("No customers found in this city.");
        }

        rs.close();
        ps.close();
    }

    static void displayCustomer(ResultSet rs) throws Exception {

        System.out.println("\nCustomer ID: "+ rs.getInt("customer_id"));
        System.out.println("Name: "+ rs.getString("customer_name"));
        System.out.println("Email: "+ rs.getString("email"));
        System.out.println("Phone: "+ rs.getString("phone"));
        System.out.println("City: "+ rs.getString("city"));
    }
}