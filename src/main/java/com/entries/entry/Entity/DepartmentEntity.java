package com.entries.entry.Entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "department")
public class DepartmentEntity {

	@jakarta.persistence.Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "deptid")
	private Long id;
	
	@Column(nullable = false, name = "dept")
	private String name;
	
	@Column
	private String location;
	
//	 @OneToMany(mappedBy = "EmployeeEntity", cascade = CascadeType.ALL)
//	 private List<EmployeeEntity> employees;

	public Long getDeptid() {
		return id;
	}

	public void setDeptid(Long deptid) {
		this.id = deptid;
	}

	public String getDname() {
		return name;
	}

	public void setDname(String name) {
		this.name = name;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}
}
