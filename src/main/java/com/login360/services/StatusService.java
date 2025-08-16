package com.login360.services;

import java.util.List;

import com.login360.dto.StatusDto;
import com.login360.model.Status;

public interface StatusService {

	Status saveOrUpdateStatus(StatusDto statusDto);

	List<StatusDto> getActiveStatus();

	List<StatusDto> getAllStatus();

	List<StatusDto> getAllByActiveAndOrder();

	Status getByStatusCode(String statusCode);

	List<Status> getStatus();

}
