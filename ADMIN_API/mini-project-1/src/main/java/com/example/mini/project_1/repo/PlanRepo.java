package com.example.mini.project_1.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.mini.project_1.entity.Plan;

public interface PlanRepo extends JpaRepository<Plan,Integer> {

}
