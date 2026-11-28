import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class OnlineOrderManagement {

    static final String URL = "jdbc:mysql://localhost:3306/order_db";
    static final String USER = "root";
    static final String PASSWORD = "Chaithu@Mysql2827";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            while (true) {
                System.out.println("\n--- Online Order Management ---");
                System.out.println("1. Insert new order");
                System.out.println("2. Display all orders");
                System.out.println("3. Search order by ID");
                System.out.println("4. Display orders by customer");
                System.out.println("5. Update order status");
                System.out.println("6. Display pending orders");
                System.out.println("7. Delete cancelled order");
                System.out.println("8. Exit");
                System.out.print("Enter your choice: ");

                int choice = sc.nextInt();
                sc.nextLine();

                if (choice == 1) {
                    System.out.print("Enter order ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter customer name: ");
                    String customer = sc.nextLine();

                    System.out.print("Enter product name: ");
                    String product = sc.nextLine();

                    System.out.print("Enter quantity: ");
                    int quantity = sc.nextInt();

                    System.out.print("Enter total amount: ");
                    double amount = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Enter order status: ");
                    String status = sc.nextLine();

                    String sql = "INSERT INTO orders VALUES (?, ?, ?, ?, ?, ?)";
                    PreparedStatement ps = con.prepareStatement(sql);

                    ps.setInt(1, id);
                    ps.setString(2, customer);
                    ps.setString(3, product);
                    ps.setInt(4, quantity);
                    ps.setDouble(5, amount);
                    ps.setString(6, status);

                    int rows = ps.executeUpdate();
                    System.out.println(rows + " order inserted successfully.");

                } else if (choice == 2) {
                    String sql = "SELECT * FROM orders";
                    PreparedStatement ps = con.prepareStatement(sql);
                    ResultSet rs = ps.executeQuery();

                    while (rs.next()) {
                        displayOrder(rs);
                    }

                } else if (choice == 3) {
                    System.out.print("Enter order ID: ");
                    int id = sc.nextInt();

                    String sql = "SELECT * FROM orders WHERE order_id = ?";
                    PreparedStatement ps = con.prepareStatement(sql);
                    ps.setInt(1, id);

                    ResultSet rs = ps.executeQuery();

                    if (rs.next()) {
                        displayOrder(rs);
                    } else {
                        System.out.println("Order not found.");
                    }

                } else if (choice == 4) {
                    System.out.print("Enter customer name: ");
                    String customer = sc.nextLine();

                    String sql = "SELECT * FROM orders WHERE customer_name = ?";
                    PreparedStatement ps = con.prepareStatement(sql);
                    ps.setString(1, customer);

                    ResultSet rs = ps.executeQuery();

                    boolean found = false;
                    while (rs.next()) {
                        displayOrder(rs);
                        found = true;
                    }

                    if (!found) {
                        System.out.println("No orders found for this customer.");
                    }

                } else if (choice == 5) {
                    System.out.print("Enter order ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter new order status: ");
                    String status = sc.nextLine();

                    String sql = "UPDATE orders SET order_status = ? WHERE order_id = ?";
                    PreparedStatement ps = con.prepareStatement(sql);
                    ps.setString(1, status);
                    ps.setInt(2, id);

                    int rows = ps.executeUpdate();

                    if (rows > 0) {
                        System.out.println("Order status updated successfully.");
                    } else {
                        System.out.println("Order not found.");
                    }

                } else if (choice == 6) {
                    String sql = "SELECT * FROM orders WHERE order_status = 'Pending'";
                    PreparedStatement ps = con.prepareStatement(sql);
                    ResultSet rs = ps.executeQuery();

                    boolean found = false;
                    while (rs.next()) {
                        displayOrder(rs);
                        found = true;
                    }

                    if (!found) {
                        System.out.println("No pending orders found.");
                    }

                } else if (choice == 7) {
                    System.out.print("Enter cancelled order ID: ");
                    int id = sc.nextInt();

                    String sql = "DELETE FROM orders WHERE order_id = ? AND order_status = 'Cancelled'";
                    PreparedStatement ps = con.prepareStatement(sql);
                    ps.setInt(1, id);

                    int rows = ps.executeUpdate();

                    if (rows > 0) {
                        System.out.println("Cancelled order deleted successfully.");
                    } else {
                        System.out.println("Cancelled order not found.");
                    }

                } else if (choice == 8) {
                    System.out.println("Exiting program.");
                    break;

                } else {
                    System.out.println("Invalid choice.");
                }
            }

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    static void displayOrder(ResultSet rs) throws Exception {
        System.out.println(
            "Order ID: " + rs.getInt("order_id") +
            ", Customer: " + rs.getString("customer_name") +
            ", Product: " + rs.getString("product_name") +
            ", Quantity: " + rs.getInt("quantity") +
            ", Total Amount: " + rs.getDouble("total_amount") +
            ", Status: " + rs.getString("order_status")
        );
    }
}