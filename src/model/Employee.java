package model;

import java.time.LocalDate;

public class Employee {
	private int id;
	private String name;
	private String role;
	private String phone;
	private double salary;
	private int points;
	private String status;
	private LocalDate joineddate;
public Employee(){}
public Employee(String name, String role, String phone, double salary, int points, String status) {
	this.name = name;
	this.role = role;
	this.phone = phone;
	this.salary = salary;
	this.points = points;
	this.status = status;
	
}
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getRole() {
	return role;
}
public void setRole(String role) {
	this.role = role;
}
public String getPhone() {
	return phone;
}
public void setPhone(String phone) {
	this.phone = phone;
}
public double getSalary() {
	return salary;
}
public void setSalary(double salary) {
	this.salary = salary;
}
public int getPoints() {
	return points;
}
public void setPoints(int points) {
	this.points = points;
}
public String getStatus() {
	return status;
}
public void setStatus(String status) {
	this.status = status;
}
public LocalDate getJoineddate() {
	return joineddate;
}
public void setJoineddate(LocalDate joineddate) {
	this.joineddate = joineddate;
}

}
