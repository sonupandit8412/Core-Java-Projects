package test;
import java.sql.*;
public class Jdbc1 {

	public static void main(String[] args) {
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			Connection con  = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1501","MYDB","MYDB");
			Statement stm = con.createStatement();
			ResultSet rs = stm.executeQuery("select * from student1");
			if(rs==null) System.out.println("Data not found");
			else System.out.println();
			} 
		catch (SQLException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
