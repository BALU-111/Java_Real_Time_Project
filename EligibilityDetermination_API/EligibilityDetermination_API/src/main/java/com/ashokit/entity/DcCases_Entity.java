package com.ashokit.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "DC_CASE")
@Data
public class DcCases_Entity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "CASE_NUM")
	private Long caseNum;
	@Column(name = "PLAN_ID")
	private Integer planId;

	@Column(name = "APP_ID")
	private Integer appId;
}
