package org.introclass;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class JdbcSampleData {

	
	{

	        try {
	            
	         Class.forName("oracle.jdbc.driver.OracleDriver");

	            
	            Connection con = DriverManager.getConnection(
	                    "jdbc:oracle:thin:@localhost:1521:xe","hr","admin" );

	           
	            String query = "select * from course";

	            
	            PreparedStatement ps = con.prepareStatement(query);

	            ResultSet rs = ps.executeQuery();

	       
	            while (rs.next()) {
	                int intData = rs.getInt("cid");
	                  System.out.println(intData);

	                String data2 = rs.getString("sname");
	                   System.out.println(data2);
	            }
	            con.close();

	        } catch (Exception e) {
	            e.printStackTrace();
	 }
  }
	
	public static void main(String[] args) {
		System.out.println("data from SQL" );
		new JdbcSampleData();
	}
	}

	
	
	
	
	
	
	
	
	

