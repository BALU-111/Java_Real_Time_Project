package com.example.mini.project_1.entity;

import java.time.LocalDate;



import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name="Plan_Master")
public class Plan {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="Plan_Id")
	private Integer planid;
	@Column(name="Plan_Name")
	private String planname;
	@Column(name="Plan_Start_Date")
	private LocalDate planstartdate;
	@Column(name="Plan_End_Date")
	private LocalDate planenddate;
	@Column(name="Plan_Category_Id")
	private Integer plancategoryid;
	@Column(name="Active_sw")
	private String activesw;
	@Column(name="Creadted_By")
	private String createdby;
	@Column(name="Updated_By")
	private String updatedby;
	@Column(name="Created_Date",updatable=false)
	@CreationTimestamp
	private LocalDate createddate;
	@Column(name="Updated_Date",insertable=false)
	@UpdateTimestamp
	private LocalDate updateddate; 
	
	
	
	
}
