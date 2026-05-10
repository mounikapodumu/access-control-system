import java.sql.*;
import java.util.Scanner;

public class Main {

        public static void main (String[] args)
        {
            try {
            //1. CREATE CONNECTION
                //Replace password with your local DB credentials
                Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/acs", "root", "yourPassword");


            //2. INSERT USER
            PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO users (username, password) VALUES (?, ?)");
            
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter username: ");
            String username = sc.nextLine();

            System.out.print("Enter password: ");
            String password = sc.nextLine();

            ps.setString(1, username);
            ps.setString(2, password);
            ps.executeUpdate();

            System.out.println("User inserted");

            Statement stmt = conn.createStatement();
            stmt.executeUpdate("INSERT INTO user_roles (user_id, role_id) VALUES (LAST_INSERT_ID(), 1)");

            //3. READ USERS
            System.out.println("\nUsers:");
            ResultSet rs = stmt.executeQuery("SELECT * FROM users");

            while (rs.next())
            {
                System.out.println(rs.getInt("id")+" - "+rs.getString("username"));
            }

            //4. ADD JOIN QUERY HERE
            System.out.println("\nUser Roles:");
            ResultSet rs2 = stmt.executeQuery("SELECT u.username, r.role_name "+
                "FROM users u "+
                "JOIN user_roles ur ON u.id = ur.user_id "+
                "JOIN roles r ON ur.role_id = r.id");
            
            while (rs2.next())
            {
                System.out.println(rs2.getString("username")+" - "+rs2.getString("role_name"));
            }
            //5. CLOSE CONNECTION
            rs.close();
            rs2.close();
            stmt.close();
            ps.close();
            sc.close();
            conn.close();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }
}