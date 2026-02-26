package com.ashokit.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ashokit.bindings.Child;
import com.ashokit.bindings.Education;
import com.ashokit.bindings.Income;
import com.ashokit.bindings.PlanSelection;
import com.ashokit.bindings.RequestChild;
import com.ashokit.bindings.Summary;
import com.ashokit.entity.CitizenAppEntity;
import com.ashokit.entity.DcCases_Entity;
import com.ashokit.entity.DcChildren_Entity;
import com.ashokit.entity.DcEducation_Entity;
import com.ashokit.entity.IncomeDetails_Entity;
import com.ashokit.entity.PlansEntity;
import com.ashokit.repo.CitizenAppEntity_Repo;
import com.ashokit.repo.Dc_Cases_Repo;
import com.ashokit.repo.Dc_Children_Repo;
import com.ashokit.repo.Dc_Education_Repo;
import com.ashokit.repo.IncomeDetails_Repo;
import com.ashokit.repo.Plans_Repo;

@Service
public class DataCollectionServiceImpl implements DataCollection_Service {

	@Autowired
	private CitizenAppEntity_Repo citizenapprepo;
	@Autowired
	private Dc_Cases_Repo dcCase;
	@Autowired
	private Plans_Repo plansRepo;
	@Autowired
	private IncomeDetails_Repo incomeRepo;
	@Autowired
	private Dc_Education_Repo educationRepo;
	@Autowired
	private Dc_Children_Repo childrenRepo;

	@Override
	public Long createCase(Integer appId) {
		Optional<CitizenAppEntity> byId = citizenapprepo.findById(appId);
		if (byId.isPresent()) {
			DcCases_Entity dc = new DcCases_Entity();
			dc.setAppId(appId);
			dcCase.save(dc);
			return dc.getCaseNum();
		}
		return 0l;
	}

	@Override
	public Map<Integer, String> planRetrieval() {
		List<PlansEntity> all = plansRepo.findAll();

		Map<Integer, String> plans = new HashMap<>();

		for (PlansEntity entity : all) {
			plans.put(entity.getPlanid(), entity.getPlanname());
			System.out.println(entity.getPlanid());
		}
//		all.forEach(a -> {
//			plans.put(a.getPlanid(), a.getPlanname());
//		System.out.println(a.getPlanid());
//
//		});
		return plans;
	}

	@Override
	public Long savePlanSelection(PlanSelection planSelection) {

		Optional<DcCases_Entity> byId = dcCase.findById(planSelection.getCaseNum());
		if(byId.isPresent()) {
			DcCases_Entity dcCases_Entity = byId.get();
		    PlansEntity byPlanname = plansRepo.findByPlanname(planSelection.getPlanName());
		 if(byPlanname!=null) {
			 Integer planid = byPlanname.getPlanid();
         dcCases_Entity.setPlanId(planid);
         dcCase.save(dcCases_Entity);
         return planSelection.getCaseNum();

		 }
		}
		return 0l;
         }
		
	

	@Override
	public Long saveIncome(Income income) {

		IncomeDetails_Entity incomeEntity = new IncomeDetails_Entity();
		BeanUtils.copyProperties(income, incomeEntity);
		incomeEntity = incomeRepo.save(incomeEntity);
		return income.getCaseNum();
	}

	@Override
	public Long saveEducation(Education education) {

		DcEducation_Entity educationEntity = new DcEducation_Entity();
		BeanUtils.copyProperties(education, educationEntity);
		educationRepo.save(educationEntity);
		return education.getCaseNum();
	}

	@Override
	public Long saveChild(RequestChild request) {
		List<Child> childs = request.getChilds();


		for (Child c : childs) {
			DcChildren_Entity childrenEntity = new DcChildren_Entity();
			BeanUtils.copyProperties(c, childrenEntity);
			childrenEntity.setCaseNum(request.getCaseNum());
			DcChildren_Entity save = childrenRepo.save(childrenEntity);
		}

	

		return request.getCaseNum();
	}

	@Override
	public Summary summary(Long caseNum) {
		String planname = "";
		IncomeDetails_Entity incomeEntity = incomeRepo.findByCaseNum(caseNum);
		DcEducation_Entity educationEntity = educationRepo.findByCaseNum(caseNum);
		List<DcChildren_Entity> childrenEntity = childrenRepo.findByCaseNum(caseNum);
		Optional<DcCases_Entity> byId = dcCase.findById(caseNum);
		if (byId.isPresent()) {
			DcCases_Entity entity = byId.get();
			Integer planId = entity.getPlanId();
			Optional<PlansEntity> plan = plansRepo.findById(planId);
			if (plan.isPresent()) {
				planname = plan.get().getPlanname();

			}
		}

//		DcCases_Entity byCaseNum = dcCase.findByCaseNum(caseNum);
//		if (byCaseNum != null) {
//			Long caseId = byCaseNum.getCaseId();
//			Integer planId = byCaseNum.getPlanId();
//			Optional<PlansEntity> plan = plansRepo.findById(planId);
//			if (plan.isPresent()) {
//				plan.get().getPlanname();
//			}
//
//		}
		// set data to summary object

		Summary plan = new Summary();
		plan.setPlanName(planname);
		Income income = new Income();
		BeanUtils.copyProperties(incomeEntity, income);
        plan.setIncome(income);
        
		Education edu = new Education();
		BeanUtils.copyProperties(educationEntity, edu);
		plan.setEducation(edu);

		List<Child> childs = new ArrayList<>();
		for (DcChildren_Entity entity : childrenEntity) {
			Child child = new Child();
			BeanUtils.copyProperties(entity, child);
			childs.add(child);
			plan.setChild(childs);

		}

		return plan;
	}

}
