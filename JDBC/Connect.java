import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Connect {
    public static void main(String[] args) {
        try {

            // Step 1 Loading the MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 2 Establishing Connection
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/JDBC", "root",
                    "root");

            // Step 3 Create Statement
            Statement stmt = con.createStatement();

            // Step 4 Excecute Query
            String sql = "SELECT * FROM Employee";

            // Step 5 Fetch Results
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                System.out.println(
                        rs.getInt(1) + " | " +
                                rs.getString(2) + " | " +
                                rs.getDouble(3));
            }

            // Step 6 Close the Connection

            rs.close();
            stmt.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private Statement createStatement() {
        throw new UnsupportedOperationException("Unimplemented method 'createStatement'");
    }
}
