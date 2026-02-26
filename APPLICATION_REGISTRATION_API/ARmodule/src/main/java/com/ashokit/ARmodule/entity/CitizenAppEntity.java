package com.ashokit.ARmodule.entity;

import java.time.LocalDate;

import java.util.Date;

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
@Table(name = "AR_TABLE")
@Data
public class CitizenAppEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "APP_ID")
	private Integer appId;
	@Column(name = "FullName")
	private String fullName;
	@Column(name = "PhoneNumber")
	private Long phoneNumber;
	@Column(name = "DOB")
	private Date dob;
	@Column(name = "EMAIL_ID")
	private String emailId;
	@Column(name = "GENDER")
	private String gender;
	@Column(name = "SSN")
	private Integer ssn;
	@Column(name = "STATE_NAME")
	private String stateName;
	@Column(name = "CREATED_BY")
	private String createdBy;
	@Column(name = "UPDATED_BY")
	private String updatedBy;
	@Column(name = "CREATED_DATE", updatable = false)
	@CreationTimestamp
	private LocalDate createdDate;
	@Column(name = "UPDATED_DATE", insertable = false)
	@UpdateTimestamp
	private LocalDate updatedDate;

}
