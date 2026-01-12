package dao;

import java.util.List;

import model.Employee;

public interface EmployeeDAO {
	boolean addEmployee(Employee employee);

	Employee getEmployeeById(int employeeId);

	List<Employee> getAllEmployees();

	boolean updateEmployeeRole(int employeeId, String role);

	boolean updateEmployeeSalary(int employeeId, double salary);

	boolean updateEmployeeStatus(int employeeId, String status);

	boolean addEmployeePoints(int employeeId, int points);


	boolean deleteEmployee(int employeeId);

}
