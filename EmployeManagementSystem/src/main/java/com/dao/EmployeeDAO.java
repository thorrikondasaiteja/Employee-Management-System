package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.model.Employee;
//import com.mysql.cj.protocol.Resultset;

public class EmployeeDAO {
	
	private Connection con;
	public EmployeeDAO(Connection con) {
		this.con=con;
	}
	public void addEmployee(Employee emp) throws SQLException {
		String sql="insert into employees (name,email,salary) values(?,?,?)";
		PreparedStatement stmt=	con.prepareStatement(sql);
		stmt.setString(1,emp.getName());
		stmt.setString(2,emp.getEmail());
		stmt.setDouble(3,emp.getSalary());
        stmt.executeUpdate();


		
	}
	public List<Employee>getallEmployess() throws SQLException{
		List<Employee>list =new ArrayList<>();
		String sql="select *from employees ORDER BY id asc";
		try(PreparedStatement ps =con.prepareStatement(sql);
		ResultSet rs=ps.executeQuery()){
			while(rs.next()) {
				Employee e=new Employee();
				e.setId(rs.getInt("id"));
				e.setName(rs.getString("name"));
				e.setEmail(rs.getString("email"));
				e.setSalary(rs.getDouble("salary"));
				list.add(e);
			}
			
		}
		return list;

}
	 public Employee getEmployeeById(int id) throws SQLException {
	        String sql = "SELECT * FROM employees WHERE id = ?";
	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setInt(1, id);
	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            Employee e = new Employee();
	            e.setId(rs.getInt("id"));
	            e.setName(rs.getString("name"));
	            e.setEmail(rs.getString("email"));
	            e.setSalary(rs.getDouble("salary"));
	            return e;
	        }
	        return null;
	    }
	public int updateEmployee(Employee emp) throws SQLException {
	    String sql = "UPDATE employees SET name=?, email=?, salary=? WHERE id=?";
	    PreparedStatement ps = con.prepareStatement(sql);
	    ps.setString(1, emp.getName());
	    ps.setString(2, emp.getEmail());
	    ps.setDouble(3, emp.getSalary());
	    ps.setInt(4, emp.getId());
	    return ps.executeUpdate();
	}
	public void deleteEmployee(int id) throws SQLException, ClassNotFoundException {
		// TODO Auto-generated method stub
		 String sql = "DELETE FROM employees WHERE id=?";
		    try (Connection con = DBConnection.getconnection();
		         PreparedStatement stmt = con.prepareStatement(sql)) {
		        stmt.setInt(1, id);
		        stmt.executeUpdate();
		    }
		}
		
	}
	
		
	
