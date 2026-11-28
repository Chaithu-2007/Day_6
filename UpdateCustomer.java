import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class UpdateCustomer {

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

            System.out.print("Enter Customer ID: ");
            int id = sc.nextInt();

            sc.nextLine();

            String selectQuery =
                "SELECT * FROM customers WHERE customer_id = ?";

            PreparedStatement ps1 =
                con.prepareStatement(selectQuery);

            ps1.setInt(1, id);

            ResultSet rs1 = ps1.executeQuery();

            if (rs1.next()) {

                System.out.println("\nExisting Customer Details:");

                System.out.println(
                    "Customer ID: " +
                    rs1.getInt("customer_id")
                );

                System.out.println(
                    "Customer Name: " +
                    rs1.getString("customer_name")
                );

                System.out.println(
                    "Email: " +
                    rs1.getString("email")
                );

                System.out.println(
                    "Phone: " +
                    rs1.getString("phone")
                );

                System.out.print("\nEnter New Email: ");
                String newEmail = sc.nextLine();

                System.out.print("Enter New Phone Number: ");
                String newPhone = sc.nextLine();

                String updateQuery =
                    "UPDATE customers SET email = ?, phone = ? " +
                    "WHERE customer_id = ?";

                PreparedStatement ps2 =
                    con.prepareStatement(updateQuery);

                ps2.setString(1, newEmail);
                ps2.setString(2, newPhone);
                ps2.setInt(3, id);

                int rows = ps2.executeUpdate();

                if (rows > 0) {
                    System.out.println(
                        "\nCustomer details updated successfully"
                    );

                    PreparedStatement ps3 =
                        con.prepareStatement(selectQuery);

                    ps3.setInt(1, id);

                    ResultSet rs2 = ps3.executeQuery();

                    if (rs2.next()) {

                        System.out.println("\nUpdated Customer Details:");

                        System.out.println(
                            "Customer ID: " +
                            rs2.getInt("customer_id")
                        );

                        System.out.println(
                            "Customer Name: " +
                            rs2.getString("customer_name")
                        );

                        System.out.println(
                            "Email: " +
                            rs2.getString("email")
                        );

                        System.out.println(
                            "Phone: " +
                            rs2.getString("phone")
                        );
                    }

                    rs2.close();
                    ps3.close();

                } else {
                    System.out.println("No record was updated");
                }

                ps2.close();

            } else {
                System.out.println("Customer ID not found");
            }

            rs1.close();
            ps1.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}