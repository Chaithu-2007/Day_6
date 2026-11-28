
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

class App {
    public static void main(String[] args) {
        //url
        String url="jdbc:mysql://localhost:3306/stud_db";
        //username
        String username="root";
        //password
        String password="Chaithu@Mysql2827";


        try{
        //establish connection
        Connection con =DriverManager.getConnection(url, username, password);
        System.out.println("Database connected!!!");

        String query="INSERT INTO students VALUES(?,?,?,?)";

        PreparedStatement ps=con.prepareStatement(query);
        ps.setInt(1,102);
        ps.setString(2,"Kala");
        ps.setString(3,"AI&DS");
        ps.setInt(4,25);

        ps.executeUpdate();
        }
        catch(Exception e){
            System.out.println("Error!!!!!!!!!!!");

        }

    }
    
}
