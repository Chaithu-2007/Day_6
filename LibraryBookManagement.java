import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

class LibraryBookManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/library_db";
        String username = "root";
        String password = "Chaithu@Mysql2827";

        try {
            Connection con = DriverManager.getConnection(
                    url, username, password);

            System.out.println("Database connected successfully!");

            int choice = 0;

            while (choice != 8) {

                System.out.println("\n===== LIBRARY BOOK MANAGEMENT =====");
                System.out.println("1. Add New Book");
                System.out.println("2. Display All Books");
                System.out.println("3. Search Book by ID");
                System.out.println("4. Search Books by Author");
                System.out.println("5. Display Books by Category");
                System.out.println("6. Update Available Copies");
                System.out.println("7. Display Out-of-Stock Books");
                System.out.println("8. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                if (choice == 1) {
                    addBook(con, sc);
                } else if (choice == 2) {
                    displayAllBooks(con);
                } else if (choice == 3) {
                    searchById(con, sc);
                } else if (choice == 4) {
                    searchByAuthor(con, sc);
                } else if (choice == 5) {
                    displayByCategory(con, sc);
                } else if (choice == 6) {
                    updateCopies(con, sc);
                } else if (choice == 7) {
                    displayOutOfStock(con);
                } else if (choice == 8) {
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

    // 1. Add new books
    static void addBook(Connection con, Scanner sc)
            throws Exception {

        System.out.print("Enter book ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter book name: ");
        String name = sc.nextLine();

        System.out.print("Enter author name: ");
        String author = sc.nextLine();

        System.out.print("Enter category: ");
        String category = sc.nextLine();

        System.out.print("Enter available copies: ");
        int copies = sc.nextInt();

        if (copies < 0) {
            System.out.println("Copies cannot be negative.");
            return;
        }

        String sql = "INSERT INTO books VALUES (?, ?, ?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setString(3, author);
        ps.setString(4, category);
        ps.setInt(5, copies);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Book added successfully!");
        }

        ps.close();
    }

    // 2. Display all books
    static void displayAllBooks(Connection con)
            throws Exception {

        PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM books");

        ResultSet rs = ps.executeQuery();

        boolean found = false;

        while (rs.next()) {
            displayBook(rs);
            found = true;
        }

        if (!found) {
            System.out.println("No books found.");
        }

        rs.close();
        ps.close();
    }

    // 3. Search book using ID
    static void searchById(Connection con, Scanner sc)
            throws Exception {

        System.out.print("Enter book ID: ");
        int id = sc.nextInt();

        PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM books WHERE book_id = ?");

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            displayBook(rs);
        } else {
            System.out.println("Book ID does not exist.");
        }

        rs.close();
        ps.close();
    }

    // 4. Search books using author name
    static void searchByAuthor(Connection con, Scanner sc)
            throws Exception {

        System.out.print("Enter author name: ");
        String author = sc.nextLine();

        PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM books WHERE author = ?");

        ps.setString(1, author);

        ResultSet rs = ps.executeQuery();

        boolean found = false;

        while (rs.next()) {
            displayBook(rs);
            found = true;
        }

        if (!found) {
            System.out.println("No books found for this author.");
        }

        rs.close();
        ps.close();
    }

    // 5. Display books by category
    static void displayByCategory(Connection con, Scanner sc)
            throws Exception {

        System.out.print("Enter category: ");
        String category = sc.nextLine();

        PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM books WHERE category = ?");

        ps.setString(1, category);

        ResultSet rs = ps.executeQuery();

        boolean found = false;

        while (rs.next()) {
            displayBook(rs);
            found = true;
        }

        if (!found) {
            System.out.println("No books found in this category.");
        }

        rs.close();
        ps.close();
    }

    // 6. Update available copies
    static void updateCopies(Connection con, Scanner sc)
            throws Exception {

        System.out.print("Enter book ID: ");
        int id = sc.nextInt();

        System.out.print("Enter new available copies: ");
        int copies = sc.nextInt();

        if (copies < 0) {
            System.out.println("Copies cannot be negative.");
            return;
        }

        PreparedStatement ps = con.prepareStatement(
                "UPDATE books SET available_copies = ? "
                + "WHERE book_id = ?");

        ps.setInt(1, copies);
        ps.setInt(2, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Available copies updated successfully!");
        } else {
            System.out.println("Book ID does not exist.");
        }

        ps.close();
    }

    // 7. Display books with zero available copies
    static void displayOutOfStock(Connection con)
            throws Exception {

        PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM books WHERE available_copies = 0");

        ResultSet rs = ps.executeQuery();

        boolean found = false;

        while (rs.next()) {
            displayBook(rs);
            found = true;
        }

        if (!found) {
            System.out.println("No out-of-stock books found.");
        }

        rs.close();
        ps.close();
    }

    // Display book details
    static void displayBook(ResultSet rs)
            throws Exception {

        System.out.println("\nBook ID: "
                + rs.getInt("book_id"));

        System.out.println("Book Name: "
                + rs.getString("book_name"));

        System.out.println("Author: "
                + rs.getString("author"));

        System.out.println("Category: "
                + rs.getString("category"));

        System.out.println("Available Copies: "
                + rs.getInt("available_copies"));

        System.out.println("----------------------");
    }
}