package com.ashokit.repo;

import java.io.Serializable;


import org.springframework.data.jpa.repository.JpaRepository;

import com.ashokit.entity.IncomeDetails_Entity;

public interface IncomeDetails_Repo extends JpaRepository<IncomeDetails_Entity,Serializable> {

	public IncomeDetails_Entity findByCaseNum(Long casenum);
	
	
}
