
import java.sql.*;

public class Updating {
    public static void main(String[] args) {
        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/JDBC", "root", "root");

            String sql = "UPDATE Employee SET salary=? WHERE emp_id=?";

            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setDouble(1, 60000);
            pstmt.setInt(2, 105);
            pstmt.executeUpdate();
            System.out.println("Record updated successfully.");

            pstmt.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}