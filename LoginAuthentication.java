import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class LoginAuthentication {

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

            int choice;

            do {
                System.out.println("\n===== LOGIN AUTHENTICATION SYSTEM =====");
                System.out.println("1. Register User");
                System.out.println("2. Login");
                System.out.println("3. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        sc.nextLine();

                        System.out.print("Enter Username: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Password: ");
                        String pass = sc.nextLine();

                        System.out.print("Enter Email: ");
                        String email = sc.nextLine();

                        String insertQuery =
                            "INSERT INTO users (username, password, email) " +
                            "VALUES (?, ?, ?)";

                        PreparedStatement ps1 =
                            con.prepareStatement(insertQuery);

                        ps1.setString(1, name);
                        ps1.setString(2, pass);
                        ps1.setString(3, email);

                        int rows = ps1.executeUpdate();

                        if (rows > 0) {
                            System.out.println(
                                "User registered successfully"
                            );
                        }

                        ps1.close();
                        break;

                    case 2:
                        sc.nextLine();

                        System.out.print("Enter Username: ");
                        String loginName = sc.nextLine();

                        System.out.print("Enter Password: ");
                        String loginPass = sc.nextLine();

                        String loginQuery =
                            "SELECT * FROM users " +
                            "WHERE username = ? AND password = ?";

                        PreparedStatement ps2 =
                            con.prepareStatement(loginQuery);

                        ps2.setString(1, loginName);
                        ps2.setString(2, loginPass);

                        ResultSet rs = ps2.executeQuery();

                        if (rs.next()) {
                            System.out.println(
                                "Login successful! Welcome " +
                                rs.getString("username")
                            );
                        } else {
                            System.out.println(
                                "Invalid username or password"
                            );
                        }

                        rs.close();
                        ps2.close();
                        break;

                    case 3:
                        System.out.println("Exiting program...");
                        break;

                    default:
                        System.out.println("Invalid choice");
                }

            } while (choice != 3);

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}