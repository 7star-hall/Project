package com.entries.entry.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.entries.entry.Entity.EmployeeEntity;

public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Long> {

}
