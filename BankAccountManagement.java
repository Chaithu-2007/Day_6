import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

class BankAccountManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/bank_db";
        String username = "root";
        String password = "Chaithu@Mysql2827";

        try {
            Connection con = DriverManager.getConnection(
                    url, username, password);

            System.out.println("Database connected successfully!");

            int choice = 0;

            while (choice != 7) {

                System.out.println("\n===== BANK ACCOUNT MANAGEMENT =====");
                System.out.println("1. Create Bank Account");
                System.out.println("2. Display All Accounts");
                System.out.println("3. Search Account by ID");
                System.out.println("4. Deposit Money");
                System.out.println("5. Withdraw Money");
                System.out.println("6. Display Updated Balance");
                System.out.println("7. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                if (choice == 1) {
                    createAccount(con, sc);
                } else if (choice == 2) {
                    displayAllAccounts(con);
                } else if (choice == 3) {
                    searchAccount(con, sc);
                } else if (choice == 4) {
                    depositMoney(con, sc);
                } else if (choice == 5) {
                    withdrawMoney(con, sc);
                } else if (choice == 6) {
                    displayBalance(con, sc);
                } else if (choice == 7) {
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

    static void createAccount(Connection con, Scanner sc)
            throws Exception {

        System.out.print("Enter account ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter customer name: ");
        String name = sc.nextLine();

        System.out.print("Enter account type: ");
        String type = sc.nextLine();

        System.out.print("Enter initial balance: ");
        double balance = sc.nextDouble();

        if (balance < 0) {
            System.out.println("Balance cannot be negative.");
            return;
        }

        PreparedStatement ps = con.prepareStatement(
                "INSERT INTO bank_accounts VALUES (?, ?, ?, ?)");

        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setString(3, type);
        ps.setDouble(4, balance);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Account created successfully!");
        }

        ps.close();
    }

    static void displayAllAccounts(Connection con)
            throws Exception {

        PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM bank_accounts");

        ResultSet rs = ps.executeQuery();

        boolean found = false;

        while (rs.next()) {
            displayAccount(rs);
            found = true;
        }

        if (!found) {
            System.out.println("No bank accounts found.");
        }

        rs.close();
        ps.close();
    }

    static void searchAccount(Connection con, Scanner sc)
            throws Exception {

        System.out.print("Enter account ID: ");
        int id = sc.nextInt();

        PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM bank_accounts WHERE account_id = ?");

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            displayAccount(rs);
        } else {
            System.out.println("Account ID does not exist.");
        }

        rs.close();
        ps.close();
    }

    static void depositMoney(Connection con, Scanner sc)
            throws Exception {

        System.out.print("Enter account ID: ");
        int id = sc.nextInt();

        System.out.print("Enter deposit amount: ");
        double amount = sc.nextDouble();

        if (amount <= 0) {
            System.out.println("Enter a valid deposit amount.");
            return;
        }

        PreparedStatement ps = con.prepareStatement(
                "UPDATE bank_accounts SET balance = balance + ? "
                + "WHERE account_id = ?");

        ps.setDouble(1, amount);
        ps.setInt(2, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Money deposited successfully!");
        } else {
            System.out.println("Account ID does not exist.");
        }

        ps.close();
    }

    static void withdrawMoney(Connection con, Scanner sc)
            throws Exception {

        System.out.print("Enter account ID: ");
        int id = sc.nextInt();

        System.out.print("Enter withdrawal amount: ");
        double amount = sc.nextDouble();

        if (amount <= 0) {
            System.out.println("Enter a valid withdrawal amount.");
            return;
        }

        PreparedStatement ps = con.prepareStatement(
                "UPDATE bank_accounts SET balance = balance - ? "
                + "WHERE account_id = ? AND balance >= ?");

        ps.setDouble(1, amount);
        ps.setInt(2, id);
        ps.setDouble(3, amount);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Withdrawal successful!");
        } else {
            System.out.println(
                    "Account not found or insufficient balance.");
        }

        ps.close();
    }

    static void displayBalance(Connection con, Scanner sc)
            throws Exception {

        System.out.print("Enter account ID: ");
        int id = sc.nextInt();

        PreparedStatement ps = con.prepareStatement(
                "SELECT balance FROM bank_accounts WHERE account_id = ?");

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("Updated Balance: "
                    + rs.getDouble("balance"));
        } else {
            System.out.println("Account ID does not exist.");
        }

        rs.close();
        ps.close();
    }

    static void displayAccount(ResultSet rs)
            throws Exception {

        System.out.println("\nAccount ID: "
                + rs.getInt("account_id"));

        System.out.println("Customer Name: "
                + rs.getString("customer_name"));

        System.out.println("Account Type: "
                + rs.getString("account_type"));

        System.out.println("Balance: "
                + rs.getDouble("balance"));

        System.out.println("----------------------");
    }
}