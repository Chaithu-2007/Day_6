import java.sql.Connection;

import java.sql.DriverManager;

import java.sql.PreparedStatement;

import java.sql.ResultSet;

import java.util.Scanner;

public class DeleteStudent {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/college_db";

        String username = "root";

        String password = "Chaithu@Mysql2827";

        try {

            Connection con = DriverManager.getConnection(

                url, username, password

            );

            System.out.println("Connected to database!!!!");

            String selectQuery = "SELECT * FROM students";

            PreparedStatement ps1 =

                con.prepareStatement(selectQuery);

            ResultSet rs1 = ps1.executeQuery();

            System.out.println("\nAll Students:");

            while (rs1.next()) {

                System.out.println(

                    rs1.getInt("student_id") + " " +

                    rs1.getString("student_name") + " " +

                    rs1.getString("department") + " " +

                    rs1.getInt("marks")

                );

            }

            System.out.print("\nEnter Student ID to delete: ");

            int id = sc.nextInt();

            String deleteQuery =

                "DELETE FROM students WHERE student_id = ?";

            PreparedStatement ps2 =

                con.prepareStatement(deleteQuery);

            ps2.setInt(1, id);

            int rows = ps2.executeUpdate();

            if (rows > 0) {

                System.out.println(

                    "Student record deleted successfully"

                );

            } else {

                System.out.println("No record was deleted");

            }

            PreparedStatement ps3 =

                con.prepareStatement(selectQuery);

            ResultSet rs2 = ps3.executeQuery();

            System.out.println("\nRemaining Students:");

            while (rs2.next()) {

                System.out.println(

                    rs2.getInt("student_id") + " " +

                    rs2.getString("student_name") + " " +

                    rs2.getString("department") + " " +

                    rs2.getInt("marks")

                );

            }

            rs1.close();

            rs2.close();

            ps1.close();

            ps2.close();

            ps3.close();

            con.close();

            sc.close();

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

    }

}

