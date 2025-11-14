package bankmanagment;

import java.sql.*;
public class Conn {
	Connection con;
	 Statement st;
	
	
	public Conn() {
	
		try {
			

			
			
			
	 con= DriverManager.getConnection("jdbc:mysql://localhost:3306","root","root");
	
	
	 st=con.createStatement();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
		
		
		
		
		
	}
	

}
