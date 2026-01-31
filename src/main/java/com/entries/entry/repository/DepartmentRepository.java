package com.entries.entry.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.entries.entry.Entity.DepartmentEntity;

public interface DepartmentRepository extends JpaRepository<DepartmentEntity, Long> {

	List<DepartmentEntity> findByName(String dname);

	Optional<DepartmentEntity> findByIdAndLocation(Long deptid, String location);
}
