
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CustomerPurchaseReport {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/college_db";
        String username = "root";
        String password = "Chaithu@Mysql2827";

        try (Connection con = DriverManager.getConnection(
                url, username, password)) {

            System.out.println("CUSTOMER PURCHASE REPORT");

            // 1. Customer names with purchased products
            String query1 =
                "SELECT c.customer_name, p.product_name " +
                "FROM customers c " +
                "JOIN orders o ON c.customer_id = o.customer_id " +
                "JOIN products p ON o.product_id = p.product_id";

            PreparedStatement ps1 = con.prepareStatement(query1);
            ResultSet rs1 = ps1.executeQuery();

            System.out.println("\n1. CUSTOMER PURCHASED PRODUCTS");

            while (rs1.next()) {
                System.out.println(
                    rs1.getString("customer_name") + " - " +
                    rs1.getString("product_name"));
            }

            // 2. Product names, quantities and total amounts
            String query2 =
                "SELECT p.product_name, o.quantity, o.total_amount " +
                "FROM orders o " +
                "JOIN products p ON o.product_id = p.product_id";

            PreparedStatement ps2 = con.prepareStatement(query2);
            ResultSet rs2 = ps2.executeQuery();

            System.out.println("\n2. PRODUCT PURCHASE DETAILS");

            while (rs2.next()) {
                System.out.println(
                    "Product: " + rs2.getString("product_name") +
                    ", Quantity: " + rs2.getInt("quantity") +
                    ", Total Amount: " + rs2.getDouble("total_amount"));
            }

            // 3. Display all customers, including those without orders
            String query3 =
                "SELECT c.customer_id, c.customer_name, " +
                "p.product_name, o.quantity, o.total_amount " +
                "FROM customers c " +
                "LEFT JOIN orders o ON c.customer_id = o.customer_id " +
                "LEFT JOIN products p ON o.product_id = p.product_id";

            PreparedStatement ps3 = con.prepareStatement(query3);
            ResultSet rs3 = ps3.executeQuery();

            System.out.println("\n3. ALL CUSTOMERS");

            while (rs3.next()) {

                String product = rs3.getString("product_name");

                System.out.print(
                    rs3.getInt("customer_id") + " - " +
                    rs3.getString("customer_name"));

                if (product == null) {
                    System.out.println(" - No orders");
                } else {
                    System.out.println(
                        " - " + product +
                        ", Quantity: " + rs3.getInt("quantity") +
                        ", Amount: " + rs3.getDouble("total_amount"));
                }
            }

            // 4. Total number of orders for each customer
            String query4 =
                "SELECT c.customer_name, COUNT(o.order_id) AS total_orders " +
                "FROM customers c " +
                "LEFT JOIN orders o ON c.customer_id = o.customer_id " +
                "GROUP BY c.customer_id, c.customer_name";

            PreparedStatement ps4 = con.prepareStatement(query4);
            ResultSet rs4 = ps4.executeQuery();

            System.out.println("\n4. TOTAL ORDERS PER CUSTOMER");

            while (rs4.next()) {
                System.out.println(
                    rs4.getString("customer_name") +
                    " - " + rs4.getInt("total_orders") + " orders");
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
