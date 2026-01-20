package courses;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class InsertFees {

    private static final String URL =
        "jdbc:mysql://localhost:3306/student_demo?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASS = "Saru@9912004952";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Course ID: ");
        int courseId = sc.nextInt();

        System.out.print("Enter Fees: ");
        double fees = sc.nextDouble();

        String sql = "INSERT INTO fees(course_id, amount) VALUES (?, ?)";

        try (
            Connection con = DriverManager.getConnection(URL, USER, PASS);
            PreparedStatement ps = con.prepareStatement(sql);
        ) {

            ps.setInt(1, courseId);
            ps.setDouble(2, fees);

            ps.executeUpdate();
            System.out.println("Fees inserted successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
        sc.close();
    }
}

