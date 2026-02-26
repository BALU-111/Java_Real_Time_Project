package com.ashokit.repo;

import java.io.Serializable;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ashokit.entity.DcCases_Entity;
import com.ashokit.entity.PlansEntity;

public interface Plans_Repo extends JpaRepository<PlansEntity,Serializable>{
	public PlansEntity findByPlanname(String planname);

}
