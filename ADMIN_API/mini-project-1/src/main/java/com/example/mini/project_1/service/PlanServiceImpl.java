package com.example.mini.project_1.service;

import java.util.HashMap;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.mini.project_1.entity.Plan;
import com.example.mini.project_1.entity.PlanCategory;
import com.example.mini.project_1.repo.PlanCategoryRepo;
import com.example.mini.project_1.repo.PlanRepo;

@Service
public class PlanServiceImpl implements PlanService {
	@Autowired
	PlanRepo planrepo;
	@Autowired
	PlanCategoryRepo plancategoryrepo;

	@Override
	public Map<Integer, String> getplancategories() {

		List<PlanCategory> categories = plancategoryrepo.findAll();
		Map<Integer, String> mapcategories = new HashMap<>();
		categories.forEach(category -> {
			mapcategories.put(category.getCategoryid(), category.getPlancategoryname());
		});

		return mapcategories;
	}

	@Override
	public Boolean saveplan(Plan plan) {
		Plan issaved = planrepo.save(plan);
//    if(issaved.getPlanid()!=null) {
//    	return true;
//    }
//    else {
//    	
//		return false;
//	}

//    return issaved.getPlanid()!=null;

		return issaved.getPlanid() != null;

	}

	@Override
	public List<Plan> getallplans() {

		return planrepo.findAll();
	}

	@Override
	public Plan getplanbyid(Integer planid) {

		Optional<Plan> findbyid = planrepo.findById(planid);

		if (findbyid.isPresent()) {
			return findbyid.get();
		}
		return null;
	}

	@Override
	public Boolean updatePlan(Plan plan) {

		Plan save = planrepo.save(plan);
		return plan.getPlanid() != null;

	}

	@Override
	public Boolean deleteplanbyid(Integer planid) {

		Boolean status = false;
		try {
			planrepo.deleteById(planid);
			status = true;
		} catch (Exception e) {
			e.printStackTrace();
		}

		return false;
	}

	@Override
	public Boolean planstatuschange(Integer planid, String status) {

		Optional<Plan> findbyid = planrepo.findById(planid);
		if (findbyid.isPresent()) {
			Plan plan = findbyid.get();
			plan.setActivesw(status);
			planrepo.save(plan);
			return true;
} 
		return false;
	}

}
