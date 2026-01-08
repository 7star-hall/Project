package com.entries.entry.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.entries.entry.Entity.DepartmentEntity;
	import com.entries.entry.repository.DepartmentRepository;

@Service
public class DepartmentService {

	@Autowired
	public DepartmentRepository repository;

	public DepartmentEntity register(DepartmentEntity department) {
		return repository.save(department);
	}
}
