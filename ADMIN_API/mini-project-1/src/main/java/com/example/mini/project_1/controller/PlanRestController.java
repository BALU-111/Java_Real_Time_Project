package com.example.mini.project_1.controller;

import java.util.List;


import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.mini.project_1.appconstants.AppConstants;
import com.example.mini.project_1.entity.Plan;
import com.example.mini.project_1.service.PlanService;
import com.example.mini.project_1.ymlhardcode.AppHardCode;


@RestController
public class PlanRestController {
	
	private PlanService planService;
	
	
	private Map<String, String> messages ;
    
	public PlanRestController(PlanService planService,AppHardCode appHardCode) {
		this.planService=planService;
		this.messages=appHardCode.getMessages();
	}

	@GetMapping("/categories")
	ResponseEntity<Map<Integer, String>> plancategories() {

		Map<Integer, String> categories = planService.getplancategories();

		return new ResponseEntity<>(categories, HttpStatus.OK);
	}

	@PostMapping("/plans")
	public ResponseEntity<String> saveplan(@RequestBody Plan plan) {
		String msg = AppConstants.EMPTY_STRING;
		//Map<String, String> messages = apphardcode.getMessages();
		Boolean saveplan = planService.saveplan(plan);
		
		if (saveplan) {
			msg = messages.get(AppConstants.PLAN_SAVE_SUCCESS);
		} else {
			msg = messages.get(AppConstants.PLAN_SAVE_FAIL);
		}
		System.out.println("PLAN RECEIVED = " + plan);

		return new ResponseEntity<String>(msg, HttpStatus.CREATED);

	}

	@GetMapping("/plans")
	public ResponseEntity<List<Plan>> plans() {

		List<Plan> allplans = planService.getallplans();
		return new ResponseEntity<>(allplans, HttpStatus.OK);

	}

	@GetMapping("/plan/{planid}")
	public ResponseEntity<Plan> editplan(@PathVariable Integer planid) {

		Plan planbyid = planService.getplanbyid(planid);

		return new ResponseEntity<>(planbyid, HttpStatus.OK);
	}

	@PutMapping("/plan")
	public ResponseEntity<String> updateplan(@RequestBody Plan plan) {
		String msg =AppConstants.EMPTY_STRING ;
		//Map<String, String> messages = apphardcode.getMessages();
		Boolean isupdated = planService.updatePlan(plan);
		if (isupdated) {
			msg = messages.get(AppConstants.PLAN_UPDATE_SUCC);
		} else {
			msg = messages.get(AppConstants.PLAN_UPDATE_FAIL);
		}
		return new ResponseEntity<>(msg, HttpStatus.OK);
	}

	@DeleteMapping("/plan/{planid}")
	public ResponseEntity<String> deleteplan(@PathVariable Integer planid) {

		String msg = AppConstants.EMPTY_STRING;
		//Map<String, String> messages = apphardcode.getMessages();
		Boolean isdeleted = planService.deleteplanbyid(planid);
		if (isdeleted) {
			msg = messages.get(AppConstants.PLAN_DELETE_SUCC);//string literals should be used in real time project as it wastes memory 
		} else {                                //if you need write same message multiple times in your project then the memory will be allocated for multiple times for the same message 
                                                //but if you create constants for these string literals the memory will be allocated only once
			msg = messages.get(AppConstants.PLAN_DELETE_FAIL);//because you write the message only once in the separate class and you will reuse that message whereever you want
                                                 
		}

		return new ResponseEntity<>(msg, HttpStatus.OK);
	}

	@PutMapping("/status-change/{planid}/{status}")
	public ResponseEntity<String> statuschange(@PathVariable Integer planid,String status) {

		String msg =AppConstants.EMPTY_STRING ;
		//Map<String, String> messages = apphardcode.getMessages(); in real time you shouldnt declare same variable these many times at each method you just declare it at class level
		Boolean isstatuschanged = planService.planstatuschange(planid, status);
		if (isstatuschanged) {
			msg = messages.get(AppConstants.PLAN_STATUS_CHANGE);
		} else {
			msg = messages.get(AppConstants.PLAN_STATUS_CHANGE_FAIL);
		}
      System.out.println(planid);
      System.out.println(status);
		return new ResponseEntity<>(msg, HttpStatus.OK);

	}

}
