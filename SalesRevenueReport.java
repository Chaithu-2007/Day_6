import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class SalesRevenueReport {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/college_db";
        String username = "root";
        String password = "Chaithu@Mysql2827";

        String displayQuery = "SELECT * FROM sales";
        String reportQuery =
                "SELECT SUM(sale_amount), AVG(sale_amount), " +
                "MAX(sale_amount), MIN(sale_amount), COUNT(*) " +
                "FROM sales";
        String dateQuery =
                "SELECT * FROM sales WHERE sale_date = ?";

        try (
            Connection con = DriverManager.getConnection(url, username, password);
            Scanner sc = new Scanner(System.in)
        ) {
            System.out.println("ALL SALES RECORDS");

            try (
                PreparedStatement ps = con.prepareStatement(displayQuery);
                ResultSet rs = ps.executeQuery()
            ) {
                while (rs.next()) {
                    System.out.println(
                        rs.getInt("sale_id") + " | " +
                        rs.getString("product_name") + " | " +
                        rs.getBigDecimal("sale_amount") + " | " +
                        rs.getDate("sale_date")
                    );
                }
            }

            System.out.println("\nSALES REVENUE REPORT");

            try (
                PreparedStatement ps = con.prepareStatement(reportQuery);
                ResultSet rs = ps.executeQuery()
            ) {
                if (rs.next()) {
                    System.out.println("Total Revenue: " + rs.getBigDecimal(1));
                    System.out.println("Average Sales Amount: " + rs.getBigDecimal(2));
                    System.out.println("Highest Sales Amount: " + rs.getBigDecimal(3));
                    System.out.println("Lowest Sales Amount: " + rs.getBigDecimal(4));
                    System.out.println("Total Transactions: " + rs.getInt(5));
                }
            }

            System.out.print("\nEnter date to search (YYYY-MM-DD): ");
            String date = sc.nextLine();

            System.out.println("\nSALES ON " + date);

            try (PreparedStatement ps = con.prepareStatement(dateQuery)) {
                ps.setDate(1, java.sql.Date.valueOf(date));

                try (ResultSet rs = ps.executeQuery()) {
                    boolean found = false;

                    while (rs.next()) {
                        found = true;
                        System.out.println(
                            rs.getInt("sale_id") + " | " +
                            rs.getString("product_name") + " | " +
                            rs.getBigDecimal("sale_amount") + " | " +
                            rs.getDate("sale_date")
                        );
                    }

                    if (!found) {
                        System.out.println("No sales found for this date.");
                    }
                }
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid date. Enter date in YYYY-MM-DD format.");
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}