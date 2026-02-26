package com.ashokit.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "INCOME_DATA")
@Data
public class IncomeDetails_Entity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "INCOME_ID")
	private Integer incomeId;
	@Column(name = "CASE_NUM")
	private Long caseNum;
	@Column(name = "EMP_INCOME")
	private Double empIncome;
	@Column(name = "PROPERTY_INCOME")
	private Double propertyIncome;
	@Column(name = "RENT_INCOME")
	private Double rentIncome;

}
