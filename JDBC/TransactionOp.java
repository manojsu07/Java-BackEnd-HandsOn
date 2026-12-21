import java.sql.*;

public class TransactionOp {
    public static void main(String[] args) {

        String path = "jdbc:mysql://localhost:3306/JDBC";
        String userName = "root";
        String password = "root";

        try (Connection con = DriverManager.getConnection(path, userName, password)) {
            con.setAutoCommit(false);

            try {
                Statement stmt = con.createStatement();

                // Deduct Money
                stmt.executeQuery(
                        "UPDATE Accounts set balance = balance - 500 where Account_No = 1002 and Balance > 0");

                // Add Money
                stmt.executeQuery("UPDATE Accounts set balance = balance + 500 where Account_No = 1003");

                con.commit();
                System.out.println("Transaction Success.....");

            } catch (Exception e) {
                con.rollback();
                System.out.println("Something Went Wrong. Transaction field and rolled Back");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
