package com.ashokit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ashokit.bindings.Income;
import com.ashokit.service.DataCollectionServiceImpl;

@RestController
public class IncomeRestController {
	@Autowired
	private DataCollectionServiceImpl dcServiceImpl;

	@PostMapping("/income")
	public ResponseEntity<Long> saveIncome(@RequestBody Income income) {

		Long saveIncome = dcServiceImpl.saveIncome(income);

		return new ResponseEntity<>(saveIncome, HttpStatus.CREATED);
	}

}
