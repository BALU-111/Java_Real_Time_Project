package com.ashokit.ARmodule.binding;

import java.util.Date;

import lombok.Data;
@Data
public class CitizenApp {

	private String fullName;
	private Long phoneNumber;
	private Date dob;
	private String emailId;
	private String gender;
	private Integer ssn;
}
