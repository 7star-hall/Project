package com.entries.entry.Entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "Employee")
public class EmployeeEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "empid")
	private Long id;
	
	@Column(name = "ename")
	private String name;
	
	@Column
	private String dept;
	
	@Column
	private double salary;
	
	@Column
	private String gender;
	
//	@OneToOne(cascade = CascadeType.ALL)
//	@JoinColumn(name = "fk_dept_id")
//	private DepartmentEntity department;
	
	public Long getEmpid() {
		return id;
	}

	public void setEmpid(Long empid) {
		this.id = empid;
	}

	public String getEname() {
		return name;
	}

	public void setEname(String ename) {
		this.name = ename;
	}

	public String getDept() {
		return dept;
	}

	public void setDept(String dept) {
		this.dept = dept;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

}
