import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

class Student_registration {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/College";
        String username = "root";
        String password = "Chaithu@Mysql2827";

        try {
            System.out.print("Enter student ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter student name:");
            String name = sc.nextLine();

            System.out.println("Enter Age:");
            int age = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter Department:");
            String department = sc.nextLine();

            System.out.println("Enter email:");
            String email = sc.nextLine();

            Connection con = DriverManager.getConnection(url, username, password);

            System.out.println("Database Connected !!!!!!");

            String query ="INSERT INTO students VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setInt(3, age);
            ps.setString(4, department);
            ps.setString(5, email);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Students inserted successfully!!!");
            }

            String query1 = "SELECT * FROM students";

            PreparedStatement ps1 = con.prepareStatement(query1);

            ResultSet rs = ps1.executeQuery();

            System.out.println("\nRegistered Students:");

            while (rs.next()) {
                int studentId = rs.getInt("id");
                String studentName = rs.getString("name");
                int studentAge = rs.getInt("age");
                String studentDepartment =rs.getString("department");
                String studentEmail = rs.getString("email");

                System.out.println(studentId + " " +studentName + " " +studentAge + " " +studentDepartment + " " +studentEmail);
            }
            rs.close();
            ps1.close();
            ps.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}