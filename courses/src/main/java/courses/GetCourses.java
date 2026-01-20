package courses;
import java.util.Scanner;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class GetCourses {
	private static final String URL="jdbc:mysql://localhost:3306/student_demo?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
	private static final String USER="root";
	private static final String PASS="Saru@9912004952";
	
	public static void GetAllCourses() throws Exception{
		String sql="Select * from courses";
        try(Connection cn=DriverManager.getConnection(URL,USER,PASS);
        		Statement st=cn.createStatement();
        		ResultSet rs=st.executeQuery(sql);){
        	
        	while(rs.next()) {
        		int id=rs.getInt("id");
        		String CC=rs.getString("coursecode");
        		String CN=rs.getString("coursename");
        		System.out.println(id+"|"+CC+"|"+CN);
        	}
        	System.out.println("End of get all courses");   	 
        } 
	}
	
	public static void GetCourseByCode(String code) {
	    String sql = "SELECT id, coursecode, coursename FROM courses WHERE coursecode = ?";

	    try ( Connection con = DriverManager.getConnection(URL, USER, PASS);
	        PreparedStatement ps = con.prepareStatement(sql);) {
	        ps.setString(1, code);
	        ResultSet rs = ps.executeQuery();

	        
	        boolean found = false;

	        while (rs.next()) {
	            found = true;
	            int id = rs.getInt("id");
	            String CC = rs.getString("coursecode");
	            String CN = rs.getString("coursename");
	            System.out.println(id + " | " + CC + " | " + CN);
	        }

	        if (!found) {
	            System.out.println("No course found with code: " + code);
	        }

	        System.out.println("End of get course by code");

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter course code:");
		String newcode=sc.nextLine();
		try {
			GetCourseByCode(newcode);
			System.out.println("-----------------------------");
			System.out.println("Get all courses");
			GetAllCourses();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		sc.close();
	}

}
