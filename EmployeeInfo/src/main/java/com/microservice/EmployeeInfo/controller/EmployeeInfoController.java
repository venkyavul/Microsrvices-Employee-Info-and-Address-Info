package com.microservice.EmployeeInfo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.microservice.EmployeeInfo.response.EmployeeInfoResponse;
import com.microservice.EmployeeInfo.service.EmployeeInfoService;

@RestController
@RequestMapping("/api/v1")
public class EmployeeInfoController {

    @Autowired
    EmployeeInfoService eis;

    @GetMapping("/getEmp/{id}")
     ResponseEntity<EmployeeInfoResponse> getEmployeeInfoById(@PathVariable("id") int eid) {
        EmployeeInfoResponse er =  eis.getEmployeeInfoById(eid);
		return ResponseEntity.ok().body(er);
    }
}
