package com.employee.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.employee.Entity.Employee;
import com.employee.exception.EmployeeNotFoundException;
import com.employee.repository.EmployeeRepository;
import com.employee.util.ResponesStructure;

@Service
public class EmployeeService {

	
	@Autowired
	EmployeeRepository repo;
	
	public ResponesStructure<Employee> add(Employee emp){
		
		
		if(repo.findByEmail(emp.getEmail()).isPresent()) {
			throw new EmployeeNotFoundException("Email already exist"+emp.getEmail());
		}
		Employee save = repo.save(emp);
		 ResponesStructure<Employee> responesStructure = new ResponesStructure<>();
		 responesStructure.setStatus(HttpStatus.CREATED.value());
		 responesStructure.setMessage("Inserted Successfully");
		 responesStructure.setData(save);
		 return responesStructure;
		
	}
	
	public ResponesStructure<Employee> getById(int id){
		Employee byid = repo.findById(id).orElseThrow(()-> new EmployeeNotFoundException("Employee with id"+ id+"Doesn't exist"));
		
		
		ResponesStructure<Employee> responesStructure = new ResponesStructure<>();
		responesStructure.setStatus(HttpStatus.OK.value());
		responesStructure.setMessage("Employee found");
		responesStructure.setData(byid);
		
		return responesStructure;
	}
	
	public ResponesStructure<List<Employee>> findByStatus(){
		List<Employee> status2 = repo.findByStatus("Active");
		
		ResponesStructure<List<Employee>> r=new ResponesStructure<>();
		r.setStatus(HttpStatus.OK.value());
		r.setMessage("Active data fetched");
		r.setData(status2);
		return r;
		
		
	}
	public ResponesStructure<List<Employee>>getAll(){
		
		List<Employee> all = repo.findAll();
		
		ResponesStructure<List<Employee>> r=new ResponesStructure<>();
		r.setStatus(HttpStatus.OK.value());
		r.setMessage(all.isEmpty() ?"Employee not found" : "Employee List Fetched");
		r.setData(all);
		return r;
		
	}
	
	public ResponesStructure<String> delete(int id){
		
		Employee employee = repo.findById(id).orElseThrow(()-> new EmployeeNotFoundException("not found"+id));
		repo.delete(employee);
		
		ResponesStructure<String> s=new ResponesStructure<>();
		s.setStatus(HttpStatus.OK.value());
		s.setMessage("deleted success");
		s.setData("employeee "+id+"deleted");
		return s;
		
	}
	
	public ResponesStructure<Employee> update(Employee emp){
		Employee employee = repo.findById(emp.getId()).orElseThrow(()-> new EmployeeNotFoundException("Employee not found"));
		
		employee.setName(emp.getName());
		employee.setEmail(emp.getEmail());
		employee.setDepartment(emp.getDepartment());
		employee.setSalary(emp.getSalary());
		employee.setStatus(emp.getStatus());
		Employee save = repo.save(employee);
		
		ResponesStructure<Employee> r= new ResponesStructure<>();
		
		r.setStatus(HttpStatus.OK.value());
		r.setData(employee);
		
		r.setMessage("updated");
		
		return r;
	
	}
	
}
