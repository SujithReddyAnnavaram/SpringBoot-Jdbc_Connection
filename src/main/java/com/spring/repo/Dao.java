package com.spring.repo;


import java.sql.Connection;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import com.spring.webdemolayer.Employee;


@Repository
public class Dao {

   
	Connection connect;
	PreparedStatement stmnt;
	ResultSet rs ;
	private static final String sql="SELECT * FROM employee";
	
	List<Employee> emp;
	
	@Autowired
   private DataSource datasource;
	
	public List<Employee> employee(){
		
		try {
			
		connect=datasource.getConnection();
		
		stmnt = connect.prepareStatement(sql);
		
		 rs = stmnt.executeQuery(sql);
		 
		 emp=new ArrayList<>();
		 
		 while(rs.next()) {

			 Employee employ=new Employee();
			 
			 employ.setId(rs.getInt(1));
			 employ.setName(rs.getString(2));
			 employ.setFloor(rs.getString(3));
			 
			 emp.add(employ);
		 }
		 
		 
		}catch(SQLException s) {
			s.printStackTrace();
		}catch(Exception e) {
			System.out.println("Exception Occured");
		}finally {
			try {
			rs.close();
			stmnt.close();
			connect.close();
			}catch(Exception e) {
				System.out.println("Exception Ocuured at Finally block");
			}
		}
	
		return emp;
	}
	
}
