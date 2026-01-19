package com.employee.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Employee {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(unique = true ,nullable = false)
	private String email;
	private String name;
	private String department;
	private int salary;
	
	@Column(nullable = false)
	private String status;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Employee(int id, String email, String name, String department, int salary, String status) {
		super();
		this.id = id;
		this.email = email;
		this.name = name;
		this.department = department;
		this.salary = salary;
		this.status = status;
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", email=" + email + ", name=" + name + ", department=" + department + ", salary="
				+ salary + ", status=" + status + "]";
	}
	public Employee() {
		super();
	}
	
	
	
}
