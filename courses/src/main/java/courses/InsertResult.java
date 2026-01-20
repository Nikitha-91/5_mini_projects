package courses;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class InsertResult {

    private static final String URL =
        "jdbc:mysql://localhost:3306/student_demo?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASS = "Saru@9912004952";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student ID: ");
        int studentId = sc.nextInt();

        sc.nextLine();
        System.out.print("Enter Result: ");
        String result = sc.nextLine();

        String sql = "INSERT INTO results(student_id, result) VALUES (?, ?)";

        try (
            Connection con = DriverManager.getConnection(URL, USER, PASS);
            PreparedStatement ps = con.prepareStatement(sql);
        ) {

            ps.setInt(1, studentId);
            ps.setString(2, result);

            ps.executeUpdate();
            System.out.println("✅ Result inserted successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
        sc.close();
    }
}
