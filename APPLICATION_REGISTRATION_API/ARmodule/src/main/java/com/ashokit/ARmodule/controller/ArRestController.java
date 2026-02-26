package com.ashokit.ARmodule.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ashokit.ARmodule.binding.CitizenApp;
import com.ashokit.ARmodule.service.ArService;

@RestController
public class ArRestController {
    @Autowired
	private ArService arservice;
	
    @PostMapping("/ar")
	public ResponseEntity<String>createCitizenApp(@RequestBody CitizenApp app){
	
		Integer appId = arservice.createApplication(app);
	
         if(appId>0) {
        	 return new ResponseEntity<>("app created with appid:"+appId,HttpStatus.OK);
         }
         else {
        	 return new ResponseEntity<>("invalid ssn",HttpStatus.BAD_REQUEST);
         }
	
}
}
