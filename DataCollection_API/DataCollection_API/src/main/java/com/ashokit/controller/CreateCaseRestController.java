package com.ashokit.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ashokit.bindings.CreateCaseResponse;
import com.ashokit.service.DataCollectionServiceImpl;

@RestController
public class CreateCaseRestController {
	@Autowired
	private DataCollectionServiceImpl dcServiceImpl;

	@PostMapping("/case/{appId}")
	public ResponseEntity<CreateCaseResponse> CaseCreate(@PathVariable Integer appId) {

		Long case1 = dcServiceImpl.createCase(appId);

		Map<Integer, String> planNames = dcServiceImpl.planRetrieval();

		CreateCaseResponse response = new CreateCaseResponse();
		response.setCaseNum(case1);
		response.setPlanNames(planNames);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}
}
