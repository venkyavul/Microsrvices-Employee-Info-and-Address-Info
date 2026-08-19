package com.microservice.EmployeeInfo.response;

import lombok.Data;

@Data
public class AddressInfoResponse {
	
		int id;
		String city;
		String state;
		long pincode;

	}

