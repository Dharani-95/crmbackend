package com.login360.services;

import java.util.List;

import com.login360.dto.AppUsersDto;
import com.login360.dto.SignupDto;
import com.login360.model.AppUsers;

public interface AppUserServices {

	AppUsers saveAppUsers(SignupDto signupDto);

	List<AppUsersDto> getAllAppUsers();

	boolean deleteUser(long id);

	AppUsersDto getAppUser(String uid);

	AppUsers getAppUserById(String uid);

	List<AppUsersDto> getActiveAppUsers();

	List<AppUsersDto> getActiveAppUsersByDepartment(String deptCode);

	AppUsersDto frameUser(AppUsers appUser,String type);
	

}