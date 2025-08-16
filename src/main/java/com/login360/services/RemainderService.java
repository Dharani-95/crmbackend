package com.login360.services;

import java.util.List;

import com.login360.dto.RemainderDto;
import com.login360.model.Remainder;

public interface RemainderService {

	Remainder saveOrUpdateRemainder(RemainderDto remainderDto);

	List<RemainderDto> getAllRemainderByToday();

	List<RemainderDto> getAllRemainder();
	
	boolean deleteRemainder(long id);

	List<RemainderDto> getAllRemainderByTodayUser(String uid);

	Remainder updateStatus(long id, String status);

}
