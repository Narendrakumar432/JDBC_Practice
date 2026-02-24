package jdbc;
import java.util.*;
import java.sql.*;

public class JdbcSQLInjection {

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
            Statement st = con.createStatement();

String query = "select count(*) from insta where uname='"+ name + " ' and pwd='" + pass + "'";

            ResultSet rs = st.executeQuery(query);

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