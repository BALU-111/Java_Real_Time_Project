package com.example.mini.project_1.entity;

import java.time.LocalDate;


import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="PLAN_CATEGORY")
@Data
public class PlanCategory {
	@Id
	@GeneratedValue
	@Column(name="PlanCategory_id")
	private Integer categoryid;
	@Column(name="PlanCategory_Name")
	private String plancategoryname;
	@Column(name="Active_Sw")
	private String activesw;
	@Column(name="Created_By")
	private String createdby;
	@Column(name="Updated_By")
    private String updatedby;	
	@Column(name="Updated_Date",insertable=false)
	@CreationTimestamp
	private LocalDate updateddate;
	@Column(name="Created_Date",updatable=false)
	@UpdateTimestamp
    private LocalDate createddate;	

}
