package com.entries.entry.Service;

import java.util.List;
import java.util.Optional;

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

	public Optional<DepartmentEntity> existingDept(Long id, String location) {
		return repository.findByIdAndLocation(id, location);	
	}

	public List<DepartmentEntity> getDepartment(String dname) {
		return repository.findByName(dname);
	}

	public DepartmentEntity updateDepartment(Long id, DepartmentEntity modifiedDepartment) {
		DepartmentEntity existing = repository.findById(id).orElseThrow(() -> new RuntimeException("Department not found"));

		existing.setDname(modifiedDepartment.getDname());
		existing.setLocation(modifiedDepartment.getLocation());

		return repository.save(existing);
	}

	public void deleteDepartment(Long id) {
		repository.deleteById(id);
	}

	public List<DepartmentEntity> getAllDepartments() {
		return repository.findAll();
	}
}
