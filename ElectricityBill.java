import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class ElectricityBill {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/college_db";
        String username = "root";
        String password = "your_password";

        try {
            Connection con = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Connected to database");

            int choice;

            do {
                System.out.println("\n===== ELECTRICITY BILL MANAGEMENT =====");
                System.out.println("1. Insert Electricity Bill");
                System.out.println("2. Display All Bills");
                System.out.println("3. Search Bill by ID");
                System.out.println("4. Display Unpaid Bills");
                System.out.println("5. Display Customers Consuming More Than 200 Units");
                System.out.println("6. Update Payment Status");
                System.out.println("7. Display Total Unpaid Amount");
                System.out.println("8. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        sc.nextLine();

                        System.out.print("Enter Bill ID: ");
                        int billId = sc.nextInt();

                        sc.nextLine();

                        System.out.print("Enter Customer Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Units Consumed: ");
                        int units = sc.nextInt();

                        System.out.print("Enter Bill Amount: ");
                        double amount = sc.nextDouble();

                        sc.nextLine();

                        System.out.print("Enter Payment Status: ");
                        String status = sc.nextLine();

                        String insertQuery =
                            "INSERT INTO electricity_bills " +
                            "VALUES (?, ?, ?, ?, ?)";

                        PreparedStatement ps1 =
                            con.prepareStatement(insertQuery);

                        ps1.setInt(1, billId);
                        ps1.setString(2, name);
                        ps1.setInt(3, units);
                        ps1.setDouble(4, amount);
                        ps1.setString(5, status);

                        int rows = ps1.executeUpdate();

                        if (rows > 0) {
                            System.out.println(
                                "Electricity bill inserted successfully"
                            );
                        }

                        ps1.close();
                        break;

                    case 2:
                        String selectQuery =
                            "SELECT * FROM electricity_bills";

                        PreparedStatement ps2 =
                            con.prepareStatement(selectQuery);

                        ResultSet rs1 = ps2.executeQuery();

                        System.out.println("\nAll Electricity Bills:");

                        while (rs1.next()) {
                            System.out.println(
                                rs1.getInt("bill_id") + " " +
                                rs1.getString("customer_name") + " " +
                                rs1.getInt("units_consumed") + " " +
                                rs1.getDouble("amount") + " " +
                                rs1.getString("payment_status")
                            );
                        }

                        rs1.close();
                        ps2.close();
                        break;

                    case 3:
                        System.out.print("Enter Bill ID to search: ");
                        int searchId = sc.nextInt();

                        String searchQuery =
                            "SELECT * FROM electricity_bills " +
                            "WHERE bill_id = ?";

                        PreparedStatement ps3 =
                            con.prepareStatement(searchQuery);

                        ps3.setInt(1, searchId);

                        ResultSet rs2 = ps3.executeQuery();

                        if (rs2.next()) {
                            System.out.println("\nBill Details:");

                            System.out.println(
                                "Bill ID: " +
                                rs2.getInt("bill_id")
                            );

                            System.out.println(
                                "Customer Name: " +
                                rs2.getString("customer_name")
                            );

                            System.out.println(
                                "Units Consumed: " +
                                rs2.getInt("units_consumed")
                            );

                            System.out.println(
                                "Amount: " +
                                rs2.getDouble("amount")
                            );

                            System.out.println(
                                "Payment Status: " +
                                rs2.getString("payment_status")
                            );
                        } else {
                            System.out.println("Bill not found");
                        }

                        rs2.close();
                        ps3.close();
                        break;

                    case 4:
                        String unpaidQuery =
                            "SELECT * FROM electricity_bills " +
                            "WHERE payment_status = 'Unpaid'";

                        PreparedStatement ps4 =
                            con.prepareStatement(unpaidQuery);

                        ResultSet rs3 = ps4.executeQuery();

                        System.out.println("\nUnpaid Electricity Bills:");

                        while (rs3.next()) {
                            System.out.println(
                                rs3.getInt("bill_id") + " " +
                                rs3.getString("customer_name") + " " +
                                rs3.getInt("units_consumed") + " " +
                                rs3.getDouble("amount") + " " +
                                rs3.getString("payment_status")
                            );
                        }

                        rs3.close();
                        ps4.close();
                        break;

                    case 5:
                        String unitsQuery =
                            "SELECT * FROM electricity_bills " +
                            "WHERE units_consumed > 200";

                        PreparedStatement ps5 =
                            con.prepareStatement(unitsQuery);

                        ResultSet rs4 = ps5.executeQuery();

                        System.out.println(
                            "\nCustomers Consuming More Than 200 Units:"
                        );

                        while (rs4.next()) {
                            System.out.println(
                                rs4.getInt("bill_id") + " " +
                                rs4.getString("customer_name") + " " +
                                rs4.getInt("units_consumed") + " " +
                                rs4.getDouble("amount")
                            );
                        }

                        rs4.close();
                        ps5.close();
                        break;

                    case 6:
                        System.out.print("Enter Bill ID: ");
                        int updateId = sc.nextInt();

                        sc.nextLine();

                        String updateQuery =
                            "UPDATE electricity_bills " +
                            "SET payment_status = ? " +
                            "WHERE bill_id = ?";

                        PreparedStatement ps6 =
                            con.prepareStatement(updateQuery);

                        ps6.setString(1, "Paid");
                        ps6.setInt(2, updateId);

                        int updatedRows = ps6.executeUpdate();

                        if (updatedRows > 0) {
                            System.out.println(
                                "Payment status updated successfully"
                            );
                        } else {
                            System.out.println("Bill ID not found");
                        }

                        ps6.close();
                        break;

                    case 7:
                        String totalQuery =
                            "SELECT SUM(amount) AS total " +
                            "FROM electricity_bills " +
                            "WHERE payment_status = 'Unpaid'";

                        PreparedStatement ps7 =
                            con.prepareStatement(totalQuery);

                        ResultSet rs5 = ps7.executeQuery();

                        if (rs5.next()) {
                            System.out.println(
                                "Total Unpaid Amount: " +
                                rs5.getDouble("total")
                            );
                        }

                        rs5.close();
                        ps7.close();
                        break;

                    case 8:
                        System.out.println("Exiting program...");
                        break;

                    default:
                        System.out.println("Invalid choice");
                }

            } while (choice != 8);

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}