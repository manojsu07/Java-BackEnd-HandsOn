import java.sql.*;

public class Insert {
    public static void main(String[] args) {
        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/JDBC", "root",
                    "root");

            String sql = "INSERT INTO Employee VALUES(?,?,?)";

            PreparedStatement pstmt = conn.prepareStatement(sql);

            pstmt.setInt(1, 105);
            pstmt.setString(2, "Ramesh");
            pstmt.setDouble(3, 50000);

            pstmt.executeUpdate();

            pstmt.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
