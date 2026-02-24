package jdbc;

import java.sql.*;

public class JdbcCRUD {

    static String url = "jdbc:mysql://localhost:3306/unisoft";
    static String username = "root";
    static String password = "Narendra@123";

    public static void main(String[] args) {

        try (Connection con = DriverManager.getConnection(url, username, password)) {

            // 1️⃣ INSERT
            String insertQuery = "INSERT INTO students(name, email, marks) VALUES (?, ?, ?)";
            PreparedStatement psInsert = con.prepareStatement(insertQuery);
            psInsert.setString(1, "Narendra");
            psInsert.setString(2, "narendra@gmail.com");
            psInsert.setInt(3, 85);
            psInsert.executeUpdate();
            System.out.println("Student Inserted Successfully!");

            // 2️⃣ UPDATE
            String updateQuery = "UPDATE students SET marks = ? WHERE id = ?";
            PreparedStatement psUpdate = con.prepareStatement(updateQuery);
            psUpdate.setInt(1, 95);
            psUpdate.setInt(2, 1);
            psUpdate.executeUpdate();
            System.out.println("Student Updated Successfully!");

            // 3️⃣ DELETE
            String deleteQuery = "DELETE FROM students WHERE id = ?";
            PreparedStatement psDelete = con.prepareStatement(deleteQuery);
            psDelete.setInt(1, 2);
            psDelete.executeUpdate();
            System.out.println("Student Deleted Successfully!");

            // 4️⃣ SELECT (with condition)
            String selectQuery = "SELECT * FROM students WHERE marks > ?";
            PreparedStatement psSelect = con.prepareStatement(selectQuery);
            psSelect.setInt(1, 80);
            ResultSet rs = psSelect.executeQuery();

            System.out.println("Students with marks > 80:");
            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getString("email") + " | " +
                        rs.getInt("marks")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}