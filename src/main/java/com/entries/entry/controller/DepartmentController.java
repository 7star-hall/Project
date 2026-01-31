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

import com.entries.entry.Entity.DepartmentEntity;
import com.entries.entry.Service.DepartmentService;

@RestController
@RequestMapping("/dept")
public class DepartmentController{

	@Autowired
	DepartmentService service;
	
	@PostMapping("/reg")
	public DepartmentEntity createdRecord(@RequestBody DepartmentEntity department) {
		return service.register(department);
	}
	
	@PostMapping("/existing")
	public Optional<DepartmentEntity> login(@RequestParam Long id, @RequestParam String location) {
		Optional<DepartmentEntity> department = service.existingDept(id, location);
		return department;
	}

	@GetMapping("/department/{dname}")
	public List<DepartmentEntity> getUsers(@PathVariable String dept) {
		return service.getDepartment(dept);
	}

	@PutMapping("/{id}")
	public DepartmentEntity updateUser(@PathVariable Long id, @RequestParam String dept, @RequestParam String location) {
		DepartmentEntity department = new DepartmentEntity();
		department.setDeptid(id);
		department.setDname(dept);
		department.setLocation(location);
		return service.updateDepartment(id, department);
	}

	@DeleteMapping("/{id}")
	public String deleteDepartment(@PathVariable Long id) {
		service.deleteDepartment(id);
		return "User deleted successfully";
	}
	
	@GetMapping("/departments")
	public List<DepartmentEntity> getAllAccountsUser() {
		return service.getAllDepartments();
	}
}
