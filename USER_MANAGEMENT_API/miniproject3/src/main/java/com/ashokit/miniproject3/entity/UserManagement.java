package com.ashokit.miniproject3.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "USER_MANAGEMENT")
@Data
public class UserManagement {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name="USER_ID")
	private Integer id;
	@Column(name="FULL_NAME")
	private String fullName;
	@Column(name="EMAIL_ID")
	private String emailId;
	@Column(name="MOBILE_NUMBER")
	private Long mobileNumber;
	@Column(name="GENDER")
	private String gender;
	@Column(name="DOB")
	private LocalDate dob;
	@Column(name="SSN")
	private Long ssn;
	@Column(name="PASSWORD")
	private String password;
	@Column(name="ACC_STATUS")
	private String accStatus;
	@Column(name="CREATED_DATE",updatable=false)
	private LocalDate createdDate;
	@Column(name="UPDATED_DATE",insertable=false)
	private LocalDate updatedDate;
	@Column(name="CREATED_BY")
	private String createdBy;
	@Column(name="UPDATED_BY")
	private String updatedBy;
}
