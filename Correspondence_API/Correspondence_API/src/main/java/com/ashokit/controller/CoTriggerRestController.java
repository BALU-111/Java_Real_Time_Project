package com.ashokit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ashokit.binding.CoResponse;
import com.ashokit.service.CoTriggersService;

import jakarta.servlet.http.HttpServletResponse;

@RestController
public class CoTriggerRestController {

	@Autowired
	private CoTriggersService coTriggersService;
	
	@GetMapping("/pdffile")
	public CoResponse processTriggers() throws Exception {
		
      return  coTriggersService.processPendingTriggers();
		
		
	}
}
