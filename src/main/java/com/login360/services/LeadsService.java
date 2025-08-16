package com.login360.services;

import java.util.List;

import com.login360.dto.LeadsDto;
import com.login360.model.Leads;

public interface LeadsService {

	Leads saveOrUpdateLeads(LeadsDto leadsDto);

	List<LeadsDto> getAllLeads();

	List<LeadsDto> getActiveLeads();

	Leads getLead(String code);

}
