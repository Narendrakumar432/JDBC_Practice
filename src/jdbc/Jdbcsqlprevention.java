package jdbc;
import java.util.*;
import java.sql.*;

public class Jdbcsqlprevention {

    public static void main(String[] args) throws ClassNotFoundException {

        try {
            String url = "jdbc:mysql://localhost:3306/login_db";
             String uname = "root";
             String pwd = "Narendra@123";

            Scanner scn = new Scanner(System.in);

            System.out.println("Enter User Name: ");
            String name = scn.nextLine();

            System.out.println("Enter Password: ");
            String pass = scn.nextLine();

            Connection con = DriverManager.getConnection(url, uname, pwd);

            String query = "SELECT COUNT(*) FROM insta WHERE uname = ? AND pwd = ?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);
            ps.setString(2, pass);

            ResultSet rs = ps.executeQuery();

            rs.next();
            int count = rs.getInt(1);

            if (count == 0) {
                System.out.println("Invalid credentials");
            } else {
                System.out.println("Valid credentials");
            }

            con.close();
            scn.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }catch(Exception e) {
        	e.printStackTrace();
        }
    }
}