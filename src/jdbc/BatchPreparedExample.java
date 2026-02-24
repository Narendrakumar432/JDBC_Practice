package jdbc;

import java.sql.*;

public class BatchPreparedExample {

    public static void main(String[] args) {

        try {

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/login_db",
                    "root",
                    "Narendra@123");

            // Disable auto-commit for transaction control
            con.setAutoCommit(false);

            String sql = "INSERT INTO insta(uname, pwd) VALUES(?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            // Batch 1
            ps.setString(1, "prepUser1");
            ps.setString(2, "1111");
            ps.addBatch();

            // Batch 2
            ps.setString(1, "prepUser2");
            ps.setString(2, "2222");
            ps.addBatch();

            // Batch 3
            ps.setString(1, "prepUser3");
            ps.setString(2, "3333");
            ps.addBatch();

            // Execute batch
            int[] result = ps.executeBatch();

            // Commit transaction
            con.commit();

            // Count affected rows
            int sum = 0;
            for (int r : result) {
                sum += r;
            }

            System.out.println("Total records inserted: " + sum);

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}