import java.sql.*;

public class Deleting {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/JDBC", "root", "root");

            String sql = "DELETE FROM Employee WHERE emp_id = ?";

            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setInt(1, 105);
            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("The User was deleted successfully");
            } else {
                System.out.println("No User found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
