package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Employee;
import util.DBConnection;

public class EmployeeDAOImplement implements EmployeeDAO{

	@Override
	public boolean addEmployee(Employee employee) {
		String query="INSERT INTO employees(name,role,phone,salary,points,status,joined_date) VALUES(?,?,?,?,?,?,?)";
		try(Connection con=DBConnection.getConnection();
				PreparedStatement ps=con.prepareStatement(query))
		{
			ps.setString(1, employee.getName());
			ps.setString(2, employee.getRole());
			ps.setString(3, employee.getPhone());
			ps.setDouble(4, employee.getSalary());
			ps.setInt(5,employee.getPoints());
			ps.setString(6, employee.getStatus());
			ps.setDate(7, java.sql.Date.valueOf(employee.getJoineddate()));
			return ps.executeUpdate()==1;
			
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public Employee getEmployeeById(int employeeId) {
		String query="SELECT * FROM employees WHERE employee_id=?";
		try(Connection con=DBConnection.getConnection();
				PreparedStatement ps=con.prepareStatement(query);
				)
		{
			Employee emp=null;
			ps.setInt(1, employeeId);
			ResultSet rs=ps.executeQuery();
			if(rs.next())
			{
				emp=new Employee();
				emp.setId(rs.getInt("employee_id"));
                emp.setName(rs.getString("name"));
                emp.setRole(rs.getString("role"));
                emp.setPhone(rs.getString("phone"));
                emp.setSalary(rs.getDouble("salary"));
                emp.setPoints(rs.getInt("points"));
                emp.setStatus(rs.getString("status"));
                emp.setJoineddate(rs.getDate("joined_date").toLocalDate());
			}
			if(emp!=null)
				return emp;
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public List<Employee> getAllEmployees() {
		List<Employee> employees=new ArrayList<>();
		String query="SELECT * FROM employees";
		try(Connection con=DBConnection.getConnection();
				PreparedStatement ps=con.prepareStatement(query);
				ResultSet rs=ps.executeQuery())
		{
			while(rs.next())
			{
				Employee emp=new Employee();
				emp.setId(rs.getInt("employee_id"));
				emp.setName(rs.getString("name"));
				emp.setRole(rs.getString("role"));
				emp.setPhone(rs.getString("phone"));
				emp.setSalary(rs.getDouble("salary"));
				emp.setPoints(rs.getInt("points"));
				emp.setStatus(rs.getString("status"));
				emp.setJoineddate(rs.getDate("joined_date").toLocalDate());
				
				employees.add(emp);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e1) {
			e1.printStackTrace();
		}
		return null;
	}

	@Override
	public boolean updateEmployeeRole(int employeeId, String role) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean updateEmployeeSalary(int employeeId, double salary) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean updateEmployeeStatus(int employeeId, String status) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean addEmployeePoints(int employeeId, int points) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean deleteEmployee(int employeeId) {
		// TODO Auto-generated method stub
		return false;
	}

}
