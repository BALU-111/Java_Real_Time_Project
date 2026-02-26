package com.ashokit.repo;

import java.io.Serializable;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ashokit.entity.CoTriggerEntity;

public interface CoTriggerRepository extends JpaRepository<CoTriggerEntity,Serializable> {
   public List<CoTriggerEntity> findByTrgStatus(String trgStatus);

public CoTriggerEntity findByCaseNum(Long caseNum);

}
