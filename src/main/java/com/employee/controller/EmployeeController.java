package com.employee.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.employee.Entity.Employee;
import com.employee.service.EmployeeService;
import com.employee.util.ResponesStructure;

@RestController

@RequestMapping("/emp")
@CrossOrigin(origins = "http://localhost:4200")
public class EmployeeController {
	
	
	@Autowired
	EmployeeService s;
	
	
	@PostMapping("/add")
	public ResponseEntity<ResponesStructure<Employee>> add(@RequestBody Employee epm) {
		ResponesStructure<Employee> responesStructure = s.add(epm);
		return  new ResponseEntity<ResponesStructure<Employee>>(HttpStatus.CREATED).ok(responesStructure);
		
		
	}

	@GetMapping("/fetch/{id}")
	public ResponseEntity<ResponesStructure<Employee>> fetchById(@PathVariable int id){
		ResponesStructure<Employee> byId = s.getById(id);
		
		return ResponseEntity.ok(byId);
	}
	
	@GetMapping("/fetch")
	
	public ResponseEntity<ResponesStructure<List<Employee>>> fetch (){
		ResponesStructure<List<Employee>> all = s.getAll();
		
		return ResponseEntity.ok(all);
	}
	
	@PutMapping("/update/{id}")
	
	public ResponseEntity<ResponesStructure<Employee>> update(
			@PathVariable int id, @RequestBody Employee emp){
		ResponesStructure<Employee> update = s.update(emp);
		return ResponseEntity.ok(update);
	}
	@GetMapping("/active")
	
	public ResponesStructure<List<Employee>> fetchByActive(){
		ResponesStructure<List<Employee>> status = s.findByStatus();
		return status;
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponesStructure<String> delete(@PathVariable int id){
		ResponesStructure<String> delete = s.delete(id);
		return delete;
	}
}
