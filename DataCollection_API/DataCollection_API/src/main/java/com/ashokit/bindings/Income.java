package com.ashokit.bindings;

import lombok.Data;

@Data
public class Income {
	private Integer incomeId;
	private Long caseNum;
	private Double empIncome;
	private Double propertyIncome;
	private Double rentIncome;
}
