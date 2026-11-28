import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class SearchProducts {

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

            System.out.print("Enter Minimum Price: ");
            double minPrice = sc.nextDouble();

            System.out.print("Enter Maximum Price: ");
            double maxPrice = sc.nextDouble();

            String query =
                "SELECT product_name, price FROM products " +
                "WHERE price BETWEEN ? AND ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setDouble(1, minPrice);
            ps.setDouble(2, maxPrice);

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            System.out.println("\nProducts within the price range:");

            while (rs.next()) {
                found = true;

                System.out.println(
                    rs.getString("product_name") + " " +
                    rs.getDouble("price")
                );
            }

            if (!found) {
                System.out.println(
                    "No products available in this price range"
                );
            }

            rs.close();
            ps.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}