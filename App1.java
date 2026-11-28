import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

class App1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/stud_db";
        String username = "root";
        String password = "Chaithu@Mysql2827";

        try {
            System.out.print("Enter student ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            System.out.print("Enter department: ");
            String department = sc.nextLine();

            System.out.print("Enter age: ");
            int age = sc.nextInt();

            Connection con = DriverManager.getConnection(url, username, password);

            System.out.println("Database connected!!!");

            String query = "INSERT INTO students VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, department);
            ps.setInt(4, age);

            ps.executeUpdate();

            System.out.println("Student inserted successfully!!!");

            ps.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}