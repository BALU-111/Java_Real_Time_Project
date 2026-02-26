package com.ashokit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ashokit.bindings.Education;
import com.ashokit.service.DataCollectionServiceImpl;

@RestController
public class EducationRestController {
	
	@Autowired
	private DataCollectionServiceImpl dcServiceImpl;
	@PostMapping("/education")
	public ResponseEntity<Long> saveEducation(@RequestBody Education education){
		
		Long saveEducation = dcServiceImpl.saveEducation(education);
		
		
		return new ResponseEntity<>(saveEducation,HttpStatus.CREATED);
		
	}

}
