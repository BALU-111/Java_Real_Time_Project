package com.ashokit.service;

import java.time.LocalDate;

import java.time.Period;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ashokit.binding.EligResponse;
import com.ashokit.entity.CitizenAppEntity;
import com.ashokit.entity.CoTriggerEntity;
import com.ashokit.entity.DcCases_Entity;
import com.ashokit.entity.DcChildren_Entity;
import com.ashokit.entity.DcEducation_Entity;
import com.ashokit.entity.EligDtlsEntity;
import com.ashokit.entity.IncomeDetails_Entity;
import com.ashokit.entity.PlansEntity;
import com.ashokit.repo.CitizenAppEntity_Repo;
import com.ashokit.repo.CoTriggerRepository;
import com.ashokit.repo.Dc_Cases_Repo;
import com.ashokit.repo.Dc_Children_Repo;
import com.ashokit.repo.Dc_Education_Repo;
import com.ashokit.repo.EligDtlsRepository;
import com.ashokit.repo.IncomeDetails_Repo;
import com.ashokit.repo.Plans_Repo;

@Service
public class EligServiceImpl implements EligService {
	@Autowired
	private Dc_Cases_Repo dcCase;
	@Autowired
	private Plans_Repo plans;
	@Autowired
	private IncomeDetails_Repo income;
	@Autowired
	private Dc_Children_Repo child;
	@Autowired
	private EligDtlsRepository eligrepo;

	@Autowired
	private CitizenAppEntity_Repo citizenAppRepo;
	@Autowired
	private Dc_Education_Repo educationrepo;
	@Autowired
	private CoTriggerRepository triggerRepo;

	@Override
	public EligResponse determineEligibility(Long caseNum) {
		Integer planId = null;
		String planName = null;
		Integer appId = null;

		Optional<DcCases_Entity> byId = dcCase.findById(caseNum);
		if (byId.isPresent()) {
			DcCases_Entity dcCases_Entity = byId.get();
			planId = dcCases_Entity.getPlanId();
			appId = dcCases_Entity.getAppId();
		}
		Optional<PlansEntity> plan = plans.findById(planId);
		if (plan.isPresent()) {
			PlansEntity plansEntity = plan.get();
			planName = plansEntity.getPlanname();

		}
		EligDtlsEntity planeligibility = planeligibility(planName, caseNum, appId);
		EligResponse eresponse = new EligResponse();
		BeanUtils.copyProperties(planeligibility, eresponse);
		eligrepo.save(planeligibility);

		CoTriggerEntity coEntity=new CoTriggerEntity();
		coEntity.setCaseNum(caseNum);
		coEntity.setTrgStatus("pending");;
		triggerRepo.save(coEntity);
		return eresponse;
	}

	private EligDtlsEntity planeligibility(String planName, Long caseNum, Integer appId) {

		Double totalIncome;
		EligDtlsEntity entity = new EligDtlsEntity();

		PlansEntity byPlanname = plans.findByPlanname(planName);
		byPlanname.getPlanstartdate();

		entity.setPlanName(planName);
		

		Optional<CitizenAppEntity> byId = citizenAppRepo.findById(appId);
		CitizenAppEntity citizenAppEntity = byId.get();

		IncomeDetails_Entity byCaseNum = income.findByCaseNum(caseNum);
		Double empIncome = byCaseNum.getEmpIncome();
		Double rentIncome = byCaseNum.getRentIncome();
		totalIncome = empIncome + rentIncome;
		Double propertyIncome = byCaseNum.getPropertyIncome();

		if (planName.equals("snap")) {

			if (totalIncome <= 45000.0) {
				entity.setPlanStatus("Approved");
				entity.setDenialReason("NA");
			} else {
				entity.setPlanStatus("denied");
				entity.setDenialReason("high income");
			}
		} else if (planName.equals("ccap")) {
			Integer noOfChild = 0;
			List<DcChildren_Entity> childs = child.findByCaseNum(caseNum);
			if (!childs.isEmpty()) {

				for (DcChildren_Entity child : childs) {
					Integer kidAge = child.getKidAge();
					noOfChild++;
					if (totalIncome <= 45000.0) {
						if (noOfChild > 0) {
							if (kidAge <= 16) {
								entity.setPlanStatus("Approved");
								entity.setDenialReason("NA");
							} else {
								entity.setPlanStatus("denied");
								entity.setDenialReason("your kid age is above 16");
							}
						} else {
							entity.setPlanStatus("denied");
							entity.setDenialReason("no of childrens are 0");
						}
					}

					else {
						entity.setPlanStatus("denied");
						entity.setDenialReason("high income");
					}
				}
			}

		}

		else if (planName.equals("medicaid")) {
			if (empIncome <= 45000.0) {
				if (propertyIncome <= 0) {
					entity.setPlanStatus("Approved");
					entity.setDenialReason("NA");
				} else {
					entity.setPlanStatus("denied");
					entity.setDenialReason("high property income");
				}
			} else {
				entity.setPlanStatus("denied");
				entity.setDenialReason("high income");
			}
		}

		else if (planName.equals("medicare")) {
			LocalDate dob = citizenAppEntity.getDob();

			int years = Period.between(dob, LocalDate.now()).getYears();

			if (years >= 65) {
				entity.setPlanStatus("Approved");
				entity.setDenialReason("NA");
			} else {
				entity.setPlanStatus("denied");
				entity.setDenialReason("your age is less than eligibility age");
			}
		}

		else if (planName.equals("njw")) {
			DcEducation_Entity education = educationrepo.findByCaseNum(caseNum);
			Integer graduationYear = education.getGraduationYear();
			int year = LocalDate.now().getYear();
			if (graduationYear < year) {
				if (empIncome <= 0) {
					entity.setPlanStatus("Approved");
					entity.setDenialReason("NA");

				} else {
					entity.setPlanStatus("denied");
					entity.setDenialReason("you are employed with salary of" + "" + empIncome);
				}
			} else {
				entity.setPlanStatus("denied");
				entity.setDenialReason("your graduation not yet completed");
			}

		}
		if (entity.getPlanStatus().equals("Approved")) {

			entity.setStartDate(LocalDate.now());
			entity.setEndDate(LocalDate.now().plusMonths(6));
			entity.setBenefitAmount(30000.0);
			entity.setHolderName(citizenAppEntity.getFullName());
			entity.setHolderSsn(citizenAppEntity.getSsn());
			entity.setCaseNum(caseNum);
		}

		return entity;
	}
}
