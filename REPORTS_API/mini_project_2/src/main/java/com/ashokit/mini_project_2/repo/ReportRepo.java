package com.ashokit.mini_project_2.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ashokit.mini_project_2.entity.Reports;
@Repository
public interface ReportRepo extends JpaRepository<Reports,Integer> {

	@Query(value="select DISTINCT PLAN_NAME from ELIGIBILITY_DTLS",nativeQuery=true)
	public List<String> findByPlanName();
	
	@Query(value="select DISTINCT PLAN_STATUS from ELIGIBILITY_DTLS",nativeQuery=true)
	public List<String> findByPlanStatus();
	
	
}
