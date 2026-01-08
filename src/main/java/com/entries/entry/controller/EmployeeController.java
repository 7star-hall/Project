package com.entries.entry.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.entries.entry.Entity.EmployeeEntity;
import com.entries.entry.Service.EmployeeService;

@RestController
@RequestMapping("/entry/employee")
public class EmployeeController {

	@Autowired
	EmployeeService service;
	
	@PostMapping("/register")
	public EmployeeEntity createdRecored(@RequestBody EmployeeEntity employee) {
		return service.register(employee);
	}
}
