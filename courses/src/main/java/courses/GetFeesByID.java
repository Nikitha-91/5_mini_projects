package courses;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class GetFeesByID {

    private static final String URL =
        "jdbc:mysql://localhost:3306/student_demo?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASS = "Saru@9912004952";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Course ID: ");
        int id = sc.nextInt();

        String sql = "SELECT amount FROM fees WHERE course_id = ?";

        try (
            Connection con = DriverManager.getConnection(URL, USER, PASS);
            PreparedStatement ps = con.prepareStatement(sql);
        ) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Fees: " + rs.getDouble("amount"));
            } else {
                System.out.println("❌ Fees not found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        sc.close();
    }
}
