package com.microservice.EmployeeInfo.response;

import lombok.Data;

@Data
public class EmployeeInfoResponse {
	
	private AddressInfoResponse ars;
	
	int eid;
	String ename;
	int age;
	String email;
	long phone;
	double sal;
	AddressInfoResponse addressinforesponse;
	

}
