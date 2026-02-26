package com.ashokit.repo;

import java.io.Serializable;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ashokit.entity.DcChildren_Entity;

public interface Dc_Children_Repo extends JpaRepository<DcChildren_Entity,Serializable> {

	public List<DcChildren_Entity> findByCaseNum(Long casenum);
	
	
	
	
}
