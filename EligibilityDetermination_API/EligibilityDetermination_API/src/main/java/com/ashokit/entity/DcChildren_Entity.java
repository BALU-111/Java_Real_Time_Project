package com.ashokit.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "DC_CHILDREN")
@Data
public class DcChildren_Entity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "KID_ID")
	private Integer kidId;
	@Column(name = "CASE_NUM")
	private Long caseNum;
	@Column(name = "KID_NAME")
	private String kidName;
	@Column(name = "KID_AGE")
	private Integer kidAge;
	@Column(name = "KID_SSN")
	private Long kidSsn;

}
