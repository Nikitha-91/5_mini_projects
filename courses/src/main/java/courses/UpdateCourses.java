package courses;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class UpdateCourses {
	private static final String URL="jdbc:mysql://localhost:3306/student_demo?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
	private static final String USER="root";
	private static final String PASS="Saru@9912004952";

		public static void main(String[] args) {
			String CC="24sdc201E";
			String newCN="Advanced Full Stack Development";
			String sql="Update courses SET coursename=? where coursecode=?";
	        try(Connection con=DriverManager.getConnection(URL,USER,PASS);
	        		PreparedStatement ps=con.prepareStatement(sql);) {
	        	ps.setString(1,newCN);
	        	ps.setString(2, CC);
	        	int rows=ps.executeUpdate();
	        	System.out.println("Updated rows = "+rows);
	        }catch(Exception e) {
	        	e.fillInStackTrace();
	        }
		}
}
