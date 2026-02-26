package com.ashokit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ashokit.bindings.PlanSelection;
import com.ashokit.service.DataCollectionServiceImpl;

@RestController
public class PlanSelectionRestController {
	@Autowired
	private DataCollectionServiceImpl dcServiceImpl;

	@PostMapping("/planSelection")
	public ResponseEntity<Long> planSelection(@RequestBody PlanSelection planSelection) {

		Long savePlanSelection = dcServiceImpl.savePlanSelection(planSelection);

		return new ResponseEntity<>(savePlanSelection, HttpStatus.CREATED);
	}

}
