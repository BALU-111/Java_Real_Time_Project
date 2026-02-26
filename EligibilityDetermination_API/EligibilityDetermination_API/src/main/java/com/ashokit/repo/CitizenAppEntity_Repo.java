package com.ashokit.repo;

import java.io.Serializable;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ashokit.entity.CitizenAppEntity;

public interface CitizenAppEntity_Repo extends JpaRepository<CitizenAppEntity,Serializable> {

}
