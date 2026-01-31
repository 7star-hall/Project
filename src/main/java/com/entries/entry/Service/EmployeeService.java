package com.entries.entry.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.entries.entry.Entity.DepartmentEntity;
import com.entries.entry.Entity.EmployeeEntity;
import com.entries.entry.repository.EmployeeRepository;

@Service
public class EmployeeService {

	@Autowired
	public EmployeeRepository repository;

	public EmployeeEntity register(EmployeeEntity employee) {
		return repository.save(employee);
	}

	public Optional<EmployeeEntity> existingEmployee(Long empid, String dept) {
		return repository.findByIdAndDept(empid, dept);
	}


	public List<EmployeeEntity> getEmployee(String ename) {
		List<EmployeeEntity> employees = repository.findByName(ename);
		return employees;
	}

	public EmployeeEntity updateEmployee(Long id, EmployeeEntity modifiedEmployee) {
		EmployeeEntity existing = repository.findById(id).orElseThrow(() -> new RuntimeException("Department not found"));

		existing.setDept(modifiedEmployee.getDept());
		existing.setEname(modifiedEmployee.getEname());
		existing.setGender(modifiedEmployee.getGender());
		existing.setSalary(modifiedEmployee.getSalary());

		return repository.save(existing);
	}

	public void deleteEmployee(Long id) {
		repository.deleteById(id);
	}

	public List<EmployeeEntity> getAllEmployees() {
		return repository.findAll();
	}
}
