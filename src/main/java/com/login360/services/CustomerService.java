package com.login360.services;

import java.util.List;
import java.util.Map;

import com.login360.dto.CustomerDto;
import com.login360.dto.JwtTokenInfo;
import com.login360.dto.ProgressDto;
import com.login360.model.Customers;

public interface CustomerService {

	Customers createOrUpdateCustomer(CustomerDto customerDto,JwtTokenInfo jwtTokenInfo);

	List<CustomerDto> getAllCustomer();

	List<CustomerDto> getAllCustomerByStatus(String statusCode,JwtTokenInfo jwtTokenInfo);

	Customers getCustomer(String cid);

	CustomerDto getCustomerById(String cid);

	long todayEnqiries();

	List<CustomerDto> todayEnqiriesDetails();

	long totalCustomers();

	long totalJoiners();

	List<ProgressDto> getCRMProgress();

	List<ProgressDto> getCourseEnquiryRatio();

	boolean deleteCustomer(String cid,JwtTokenInfo jwtToken);
	
	List<CustomerDto> searchCustomer(String key);

	CustomerDto generateCustomerDetails(Customers customers);

	Map<String,Object> getCustomerByMobile(String number);

}
