package com.ashokit.repo;

import java.io.Serializable;


import org.springframework.data.jpa.repository.JpaRepository;

import com.ashokit.entity.CitizenAppEntity;

public interface CitizenAppRepository extends JpaRepository<CitizenAppEntity,Serializable>{

}
