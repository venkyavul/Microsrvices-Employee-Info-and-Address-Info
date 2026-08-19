package com.microservice.EmployeeInfo.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

import com.microservice.EmployeeInfo.service.EmployeeInfoService;

@Configuration
public class EmployeeInfoConfi {

	@Bean
	public ModelMapper mapperbean() {
		return new ModelMapper();
	}
	
	@Bean
	public RestTemplate rt (){
		return new RestTemplate();
	}

}
