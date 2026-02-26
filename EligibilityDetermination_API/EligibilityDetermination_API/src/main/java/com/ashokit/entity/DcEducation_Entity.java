package com.ashokit.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "DC_EDUCATION")
@Data
public class DcEducation_Entity {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name = "EDU_ID")
	private Integer eduId;

	@Column(name = "CASE_NUM")
	private Long caseNum;
	
	@Column(name = "HIGHEST_DEGREE")
	private String highestDegree;
	
	@Column(name = "GRADUATION_YEAR")
	private Integer graduationYear;
	
	@Column(name = "UNIVERSITY_NAME")
    private String universityName;

}
