package com.bway.springproject.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "department_tble")
public class Department {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "dept_id") 
	private int deptId;
	@Column(name = "dept_name") 
	private String deptName;
	@Column(name = "dept_head") 
	private String deptHead;
	@Column(name = "dept_phone") 
	private String deptPhone;

}
