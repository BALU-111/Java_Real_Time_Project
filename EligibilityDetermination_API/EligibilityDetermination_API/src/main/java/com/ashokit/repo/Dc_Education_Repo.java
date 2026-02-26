package com.ashokit.repo;

import java.io.Serializable;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ashokit.entity.DcEducation_Entity;

public interface Dc_Education_Repo extends JpaRepository<DcEducation_Entity,Serializable>{
    public DcEducation_Entity findByCaseNum(Long casenum);
}
