package com.microservice.EmployeeInfo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="EmployeeInfo")
@Data
public class EmployeeInfo {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	int eid;
	String ename;
	int age;
	String email;
	long phone;
	double sal;
	

}
