package jdbc;

import java.sql.*;

public class JdbcBasic {

    public static void main(String[] args) 
            throws SQLException, ClassNotFoundException {

        String url = "jdbc:mysql://localhost:3306/unisoft";
        String uname = "root";
        String pass = "Narendra@123";

        String query = "select * from students";

        Class.forName("com.mysql.cj.jdbc.Driver");

        Connection c = DriverManager.getConnection(url, uname, pass);
        Statement st = c.createStatement();
        ResultSet rs = st.executeQuery(query);

        while (rs.next()) {
            String username = rs.getInt(1)+":"+ rs.getString("name");
            System.out.println(username);
        }

        st.close();
        c.close();
    }
}