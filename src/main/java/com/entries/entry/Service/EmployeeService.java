package com.entries.entry.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.entries.entry.Entity.EmployeeEntity;
import com.entries.entry.repository.EmployeeRepository;

@Service
public class EmployeeService {

	@Autowired
	public EmployeeRepository repository;

	public EmployeeEntity register(EmployeeEntity employee) {
		return repository.save(employee);
	}
}
