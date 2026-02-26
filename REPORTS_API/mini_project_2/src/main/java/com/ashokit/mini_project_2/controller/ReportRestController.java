package com.ashokit.mini_project_2.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ashokit.mini_project_2.searchrequest.SearchRequest;
import com.ashokit.mini_project_2.searchresponse.SearchResponse;
import com.ashokit.mini_project_2.service.ReportService;

import jakarta.servlet.http.HttpServletResponse;

@RestController
public class ReportRestController {
	@Autowired
	private ReportService reportservice;

	@GetMapping("/plannames")
	public ResponseEntity<List<String>> planNames() {
		System.out.println("planames controller");
		List<String> uniquePlanNames = reportservice.uniquePlanNames();

		return new ResponseEntity<>(uniquePlanNames, HttpStatus.OK);// why new object?
	} // because ResponseEntity is a class not a static method
		// to send an http response with body and status you must create an object of it
		// using new

	@GetMapping("/planstatus")
	public ResponseEntity<List<String>> planStatus() {

		List<String> uniquePlanStatus = reportservice.uniquePlanStatus();

		return new ResponseEntity<>(uniquePlanStatus, HttpStatus.OK);
	}

	@PostMapping("/search")
	public ResponseEntity<List<SearchResponse>> search(@RequestBody SearchRequest serachrequest) {
		List<SearchResponse> searchresponse = reportservice.searchRequest(serachrequest);
		return new ResponseEntity<>(searchresponse, HttpStatus.OK);
	}

	@GetMapping("/excel")
	void generateExcel(HttpServletResponse response) throws Exception {
		response.setContentType("application/octet-stream");

		String headerkey = "content-Disposition";
		String headervalue = "attachement;filename=data.xls";
		response.setHeader(headerkey, headervalue);

		reportservice.generateExcel(response);
	}

	@GetMapping("/pdf")
	public void pdfGenerate(HttpServletResponse response) throws Exception {
		response.setContentType("application/pdf");

		String headerkey = "content-disposition";// it decides whether the browser should download the file or display
													// the file
		String headervalue = "attachement;filename=data.pdf";// if the header is these values then it will be downloaded
																// because attachement means download

		response.setHeader(headerkey, headervalue);
		reportservice.generatePdf(response);
	}

}
