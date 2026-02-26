package com.ashokit.mini_project_2.entity;

import java.time.LocalDate;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
@Data
@Entity
@Table(name="ELIGIBILITY_DTLS")
public class Reports {
	@Id
	@Column(name="ID")
	private Integer id;
	@Column(name="PLAN_NAME")
	private String planname;
	@Column(name="PLAN_STATUS")
	private String planstatus;
	@Column(name="START_DATE")
    private LocalDate startdate;
	@Column(name="END_DATE")
    private LocalDate enddate;
	@Column(name="NAME")
    private String name;
	@Column(name="EMAIL")
    private  String email;
	@Column(name="MOBILE_NUMBER")
    private Integer mobilenumber;
	@Column(name="Gender")
    private String gender;
	@Column(name="SSN")
    private Long ssn;
	@Column(name="CREATED_BY")
	private String createdby;
	@Column(name="UPDATED_BY")
	private String updatedby;
	@CreationTimestamp
	@Column(name="CREATED_DATE",updatable=false)
	private LocalDate createddate;
	@UpdateTimestamp
	@Column(name="UPDATED_DATE",insertable=false)
	private LocalDate updateddate;

}
