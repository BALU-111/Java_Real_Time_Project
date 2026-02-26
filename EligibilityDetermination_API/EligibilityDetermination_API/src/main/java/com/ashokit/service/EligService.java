package com.ashokit.service;

import com.ashokit.binding.EligResponse;

public interface EligService {

	public EligResponse determineEligibility(Long caseNum);
}
