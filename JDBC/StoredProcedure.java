import java.sql.*;

public class StoredProcedure {
    public static void main(String[] args) {
        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/JDBC", "root", "root");

            String sql = "{call UpdateSalary(?,?)}";

            CallableStatement callable = con.prepareCall(sql);

            callable.setInt(1, 101);
            callable.setDouble(2, 45000.0);

            ResultSet rs = null;
            int rowsAffected = 0;
            boolean execute = callable.execute();

            // If callable.execute returns true We can get Object of ResultSet
            if (execute) {
                rs = callable.getResultSet();

                // If callable.execute returns false we can get number of rows affected
            } else {
                rowsAffected = callable.getUpdateCount();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
