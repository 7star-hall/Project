package com.entries.entry.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.entries.entry.Entity.EmployeeEntity;
import com.entries.entry.Service.EmployeeService;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

	@Autowired
	EmployeeService service;
	
	@PostMapping("/register")
	public EmployeeEntity createdRecored(@RequestBody EmployeeEntity employee) {
		return service.register(employee);
	}
	
	@PostMapping("/login")
	public Optional<EmployeeEntity> login(@RequestParam Long empid, @RequestParam String dept) {
		Optional<EmployeeEntity> employee = service.existingEmployee(empid, dept);
		return employee;
	}

	@GetMapping("/{ename}")
	public List<EmployeeEntity> getUsers(@PathVariable String ename) {
		return service.getEmployee(ename);
	}

	@PutMapping("/{id}")
	public EmployeeEntity updateUser(@PathVariable Long id, @RequestParam String dept, @RequestParam String ename, 
			@RequestParam String gender, @RequestParam double salary) {
		
		EmployeeEntity employee = new EmployeeEntity();
		employee.setEmpid(id);
		employee.setDept(dept);
		employee.setEname(ename);
		employee.setGender(gender);
		employee.setSalary(salary);
		return service.updateEmployee(id, employee);
	}

	@DeleteMapping("/{id}")
	public String deleteDepartment(@PathVariable Long id) {
		service.deleteEmployee(id);
		return "User deleted successfully";
	}
	
	@GetMapping("/accounts")
	public List<EmployeeEntity> getAllAccountsUser() {
		return service.getAllEmployees();
	}
}
