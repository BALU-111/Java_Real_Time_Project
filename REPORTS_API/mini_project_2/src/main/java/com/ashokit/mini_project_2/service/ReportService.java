package com.ashokit.mini_project_2.service;

import java.util.List;


import com.ashokit.mini_project_2.searchrequest.SearchRequest;
import com.ashokit.mini_project_2.searchresponse.SearchResponse;

import jakarta.servlet.http.HttpServletResponse;

public interface ReportService {
public List<String> uniquePlanNames();
public List<String> uniquePlanStatus();
public List<SearchResponse> searchRequest(SearchRequest request);
public void  generateExcel(HttpServletResponse response)throws Exception;
//public HttpServletResponse generateExcel(); you can write in this way also
public void generatePdf(HttpServletResponse response) throws Exception;
  
	
	
	
}
