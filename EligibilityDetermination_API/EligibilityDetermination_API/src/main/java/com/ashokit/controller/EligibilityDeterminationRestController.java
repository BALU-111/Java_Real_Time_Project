package com.ashokit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.ashokit.binding.EligResponse;
import com.ashokit.service.EligServiceImpl;

@RestController
public class EligibilityDeterminationRestController {
	@Autowired
	private EligServiceImpl eligServiceImpl;

	@GetMapping("/determine/{caseNum}")
	public ResponseEntity<EligResponse> eligdetermine(@PathVariable Long caseNum) {
		EligResponse determineEligibility = eligServiceImpl.determineEligibility(caseNum);
		return new ResponseEntity<>(determineEligibility, HttpStatus.OK);
	}
}
