package com.example.mini.project_1.service;

import java.util.List;
import java.util.Map;

import com.example.mini.project_1.entity.Plan;

public interface PlanService {
	public Map<Integer, String> getplancategories();

	public Boolean saveplan(Plan plan);

	public List<Plan> getallplans();

	public Plan getplanbyid(Integer planid);

	public Boolean updatePlan(Plan plan);

	public Boolean deleteplanbyid(Integer planid);

	public Boolean planstatuschange(Integer planid, String status);

}
