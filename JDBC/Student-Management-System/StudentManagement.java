import java.sql.*;
import java.util.Scanner;

public class StudentManagement {
    public static void main(String[] args) {

        Scanner scn = new Scanner(System.in);
        Connection conn = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/collage_db", "root", "root");

            while (true) {
                System.out.println("\n......Operations........\n");
                System.out.println("1. Add Student Record");
                System.out.println("2. Display All Students");
                System.out.println("3. Delete Students");
                System.out.println("4. Exit\n");

                int choice = 0;
                System.out.print("Enter you choose: ");
                choice = scn.nextInt();

                switch (choice) {

                    case 1:
                        String sql = "INSERT INTO students values(?,?,?,?,?,?)";
                        PreparedStatement pstmt = conn.prepareStatement(sql);

                        System.out.print("\nEnter Roll Number: ");
                        pstmt.setInt(1, scn.nextInt());

                        scn.nextLine();

                        System.out.print("Enter Name: ");
                        pstmt.setString(2, scn.nextLine());

                        System.out.print("Enter Email ID: ");
                        pstmt.setString(3, scn.next());

                        scn.nextLine();
                        System.out.print("Enter Course Name: ");
                        pstmt.setString(4, scn.nextLine());

                        System.out.print("Enter Marks: ");
                        pstmt.setDouble(5, scn.nextDouble());

                        System.out.print("Enter City: ");
                        pstmt.setString(6, scn.next());

                        int rowsAffected = pstmt.executeUpdate();
                        System.out.println("\nInserted Successfully " + rowsAffected + " rows affected.....");

                        pstmt.close();
                        break;

                    case 2:

                        Statement stmt = conn.createStatement();

                        ResultSet rs = stmt.executeQuery("SELECT * FROM students");
                        System.err.println("\n......Results....\n");
                        while (rs.next()) {
                            System.out.println(rs.getInt(1) + " | " + rs.getString(2) + " | " + rs.getString(3) + " | "
                                    + rs.getString(4) + " | " + rs.getDouble(5) + " | " + rs.getString(6));
                        }

                        stmt.close();
                        break;

                    case 3:
                        String sql2 = "DELETE FROM students WHERE roll_no = ?";

                        PreparedStatement pstmt2 = conn.prepareStatement(sql2);

                        System.out.print("Enter Roll Number: ");
                        pstmt2.setInt(1, scn.nextInt());

                        int rows = pstmt2.executeUpdate();

                        if (rows > 0) {
                            System.out.println("The User was deleted successfully");
                        } else {
                            System.out.println("No User found");
                        }
                        pstmt2.close();
                        break;

                    case 4:
                        System.out.println("Exiting.........");
                        scn.close();
                        conn.close();

                        return;

                    default:
                        System.out.println("Invalid Input....");
                        break;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}