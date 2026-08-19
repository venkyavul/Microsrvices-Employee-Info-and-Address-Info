package com.microservice.EmployeeInfo.service;

import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.microservice.EmployeeInfo.model.EmployeeInfo;
import com.microservice.EmployeeInfo.repo.EmployeeInfoRepo;
import com.microservice.EmployeeInfo.response.AddressInfoResponse;
import com.microservice.EmployeeInfo.response.EmployeeInfoResponse;
@Service
public class EmployeeInfoService {
	@Autowired
	EmployeeInfoRepo eir;

	@Autowired
	ModelMapper mm;
	
	@Autowired
	RestTemplate rt;
	

	public EmployeeInfoResponse getEmployeeInfoById(int eid) {
		Optional<EmployeeInfo> e = eir.findById(eid);
		EmployeeInfoResponse er = mm.map(e, EmployeeInfoResponse.class);
		
		AddressInfoResponse ars = rt.getForObject("http://localhost:8182/as/addressinfo/{id}",
				AddressInfoResponse.class,eid);
		er.setAddressinforesponse(ars);
		return er;
		
		

	}

}