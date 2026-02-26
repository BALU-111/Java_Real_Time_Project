package com.ashokit.controller;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ashokit.bindings.RequestChild;
import com.ashokit.bindings.Summary;
import com.ashokit.service.DataCollectionServiceImpl;

@RestController
public class ChildRestController {

	@Autowired
	private DataCollectionServiceImpl dcServiceImpl;

	@PostMapping("/childrens")
	public ResponseEntity<Summary> saveChilds(@RequestBody RequestChild childs) {

		Long caseNum = dcServiceImpl.saveChild(childs);
		Summary summary = dcServiceImpl.summary(caseNum);

		return new ResponseEntity<>(summary, HttpStatus.OK);

	}
}
