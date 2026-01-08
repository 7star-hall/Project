package com.entries.entry.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.entries.entry.Entity.DepartmentEntity;
import com.entries.entry.Service.DepartmentService;

@RestController
@RequestMapping(name = "/dept")
public class DepartmentController{

	@Autowired
	DepartmentService service;
	
	@PostMapping("/reg")
	public DepartmentEntity createdRecord(@RequestBody DepartmentEntity department) {
		return service.register(department);
	}
}
