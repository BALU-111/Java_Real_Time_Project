package com.ashokit.repo;

import java.io.Serializable;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ashokit.entity.DcCases_Entity;

public interface Dc_Cases_Repo extends JpaRepository<DcCases_Entity,Serializable> {

	public DcCases_Entity findByCaseNum(Long caseNum);
}
