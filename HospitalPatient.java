import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class HospitalPatient {

    static Scanner sc = new Scanner(System.in);

    static String url = "jdbc:mysql://localhost:3306/hospital_db";
    static String username = "root";
    static String password = "Chaithu@Mysql2827";

    static Connection con;

    public static void main(String[] args) {

        try {
            con = DriverManager.getConnection(url, username, password);

            System.out.println("Database connected successfully!");

            int choice;

            do {
                System.out.println("\n--- Hospital Patient Registration ---");
                System.out.println("1. Register New Patient");
                System.out.println("2. Display All Patients");
                System.out.println("3. Search Patient by ID");
                System.out.println("4. Search Patients by Disease");
                System.out.println("5. Update Assigned Doctor");
                System.out.println("6. Delete Patient");
                System.out.println("7. Display Patients by Doctor");
                System.out.println("8. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        registerPatient();
                        break;

                    case 2:
                        displayPatients();
                        break;

                    case 3:
                        searchPatientById();
                        break;

                    case 4:
                        searchPatientsByDisease();
                        break;

                    case 5:
                        updateDoctor();
                        break;

                    case 6:
                        deletePatient();
                        break;

                    case 7:
                        displayPatientsByDoctor();
                        break;

                    case 8:
                        System.out.println("Program ended.");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } while (choice != 8);

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // 1. Register New Patient
    static void registerPatient() throws Exception {

        String sql = "INSERT INTO patients VALUES (?, ?, ?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(sql);

        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Patient Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Disease: ");
        String disease = sc.nextLine();

        System.out.print("Enter Doctor Name: ");
        String doctor = sc.nextLine();

        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setInt(3, age);
        ps.setString(4, disease);
        ps.setString(5, doctor);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Patient registered successfully!");
        }

        ps.close();
    }

    // 2. Display All Patients
    static void displayPatients() throws Exception {

        String sql = "SELECT * FROM patients";

        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        System.out.println("\n--- All Registered Patients ---");

        while (rs.next()) {

            System.out.println(
                rs.getInt("patient_id") + " | " +
                rs.getString("patient_name") + " | " +
                rs.getInt("age") + " | " +
                rs.getString("disease") + " | " +
                rs.getString("doctor_name")
            );
        }

        rs.close();
        ps.close();
    }

    // 3. Search Patient by ID
    static void searchPatientById() throws Exception {

        String sql = "SELECT * FROM patients WHERE patient_id = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            System.out.println("Patient ID: " + rs.getInt("patient_id"));
            System.out.println("Patient Name: " + rs.getString("patient_name"));
            System.out.println("Age: " + rs.getInt("age"));
            System.out.println("Disease: " + rs.getString("disease"));
            System.out.println("Doctor: " + rs.getString("doctor_name"));

        } else {
            System.out.println("Patient not found!");
        }

        rs.close();
        ps.close();
    }

    // 4. Search Patients by Disease
    static void searchPatientsByDisease() throws Exception {

        String sql = "SELECT * FROM patients WHERE disease = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        sc.nextLine();

        System.out.print("Enter Disease Name: ");
        String disease = sc.nextLine();

        ps.setString(1, disease);

        ResultSet rs = ps.executeQuery();

        boolean found = false;

        while (rs.next()) {

            found = true;

            System.out.println(
                rs.getInt("patient_id") + " | " +
                rs.getString("patient_name") + " | " +
                rs.getInt("age") + " | " +
                rs.getString("disease") + " | " +
                rs.getString("doctor_name")
            );
        }

        if (!found) {
            System.out.println("No patients found with this disease.");
        }

        rs.close();
        ps.close();
    }

    // 5. Update Assigned Doctor
    static void updateDoctor() throws Exception {

        String sql = "UPDATE patients SET doctor_name = ? WHERE patient_id = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        sc.nextLine();

        System.out.print("Enter New Doctor Name: ");
        String doctor = sc.nextLine();

        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();

        ps.setString(1, doctor);
        ps.setInt(2, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Doctor updated successfully!");
        } else {
            System.out.println("Patient not found!");
        }

        ps.close();
    }

    // 6. Delete Patient
    static void deletePatient() throws Exception {

        String sql = "DELETE FROM patients WHERE patient_id = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        System.out.print("Enter Patient ID to Delete: ");
        int id = sc.nextInt();

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Patient deleted successfully!");
        } else {
            System.out.println("Patient not found!");
        }

        ps.close();
    }

    // 7. Display Patients by Doctor
    static void displayPatientsByDoctor() throws Exception {

        String sql = "SELECT * FROM patients WHERE doctor_name = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        sc.nextLine();

        System.out.print("Enter Doctor Name: ");
        String doctor = sc.nextLine();

        ps.setString(1, doctor);

        ResultSet rs = ps.executeQuery();

        boolean found = false;

        while (rs.next()) {

            found = true;

            System.out.println(
                rs.getInt("patient_id") + " | " +
                rs.getString("patient_name") + " | " +
                rs.getInt("age") + " | " +
                rs.getString("disease") + " | " +
                rs.getString("doctor_name")
            );
        }

        if (!found) {
            System.out.println("No patients found for this doctor.");
        }

        rs.close();
        ps.close();
    }
}