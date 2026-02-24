package jdbc;

import java.sql.*;

public class JdbcBatch {

    public static void main(String[] args) {

        try (
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/login_db",
                    "root",
                    "Narendra@123");

            Statement st = con.createStatement();
        ) {

            // Add queries to batch (non-select only)

            st.addBatch("INSERT INTO insta(uname, pwd) VALUES('batchUser1','1111')");
            st.addBatch("INSERT INTO insta(uname, pwd) VALUES('batchUser2','2222')");
            st.addBatch("UPDATE insta SET pwd='9999' WHERE uname='narendra'");
            st.addBatch("DELETE FROM insta WHERE uname='user1'");

            // Execute batch
            int[] result = st.executeBatch();

            // Calculate total affected rows
            int sum = 0;
            for (int i = 0; i < result.length; i++) {
                sum += result[i];
            }

            System.out.println("Total number of records affected: " + sum);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}