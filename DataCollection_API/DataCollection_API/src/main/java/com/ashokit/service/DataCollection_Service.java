package com.ashokit.service;


import java.util.Map;

import com.ashokit.bindings.Education;
import com.ashokit.bindings.Income;
import com.ashokit.bindings.PlanSelection;
import com.ashokit.bindings.RequestChild;
import com.ashokit.bindings.Summary;

public interface DataCollection_Service {
	public Long createCase(Integer appid);
	public Map<Integer,String> planRetrieval();
	public Long savePlanSelection(PlanSelection planSelection);
	public Long saveIncome(Income income);
	public Long saveEducation(Education education);
	public Long saveChild(RequestChild childs);
	public Summary summary(Long caseNum);
	
}
