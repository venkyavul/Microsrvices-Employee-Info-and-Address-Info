package com.microservice.EmployeeInfo.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.microservice.EmployeeInfo.model.EmployeeInfo;
@Repository
public interface EmployeeInfoRepo extends JpaRepository<EmployeeInfo,Integer>{

}
