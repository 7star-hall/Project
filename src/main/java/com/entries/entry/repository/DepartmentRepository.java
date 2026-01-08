package com.entries.entry.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.entries.entry.Entity.DepartmentEntity;

public interface DepartmentRepository extends JpaRepository<DepartmentEntity, Long> {

}
