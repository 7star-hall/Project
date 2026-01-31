package com.entries.entry.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.entries.entry.Entity.EmployeeEntity;

public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Long> {

	List<EmployeeEntity> findByName(String ename);

	Optional<EmployeeEntity> findByIdAndDept(Long empid, String dept);
}
