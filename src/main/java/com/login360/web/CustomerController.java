package com.login360.web;

import java.util.Collections;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.login360.dto.CustomerDto;
import com.login360.dto.JwtTokenInfo;
import com.login360.model.Customers;
import com.login360.services.CustomerService;
import com.login360.util.FrameResponseUtil;
import com.login360.util.JwtServiceUtil;
import com.login360.util.ResponseMessageUtil;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/services/customer")
public class CustomerController {

	private final CustomerService customerService;
	private final JwtServiceUtil jwtServiceUtil;

	public CustomerController(CustomerService customerService, JwtServiceUtil jwtServiceUtil) {
		this.customerService = customerService;
		this.jwtServiceUtil = jwtServiceUtil;
	}

	@PostMapping("/save")
	public ResponseEntity<Map<String, Object>> saveCustomerInfo(@RequestBody CustomerDto customerDto,
			HttpServletRequest request) {
		log.debug("saveCustomerInfo - Received customer data: {}", customerDto);
		if (customerDto == null || customerDto.getName() == null || customerDto.getMobileNumber() == null) {
			return FrameResponseUtil.generateResponse("Invalid customer data", HttpStatus.BAD_REQUEST);
		}
		try {
			final JwtTokenInfo jwtTokenInfo = jwtServiceUtil.getTokenInfo(request);
			final Customers customer = customerService.createOrUpdateCustomer(customerDto, jwtTokenInfo);
			return customer != null
					? FrameResponseUtil.generateResponse(ResponseMessageUtil.SUCCESS, "customer", customer,
							HttpStatus.OK)
					: FrameResponseUtil.generateResponse(ResponseMessageUtil.FAILED, HttpStatus.BAD_REQUEST);
		} catch (Exception e) {
			log.error("Error occurred while saving customer information", e);
			return FrameResponseUtil.generateResponse("An error occurred while processing the request",
					HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/get/all")
	public ResponseEntity<List<CustomerDto>> getAllCustomerInfo() {
		log.info("getAllCustomerInfo - Fetching all customers");
		return new ResponseEntity<>(customerService.getAllCustomer(), HttpStatus.OK);
	}

	@GetMapping("/search/all")
	public ResponseEntity<List<CustomerDto>> searchCustomerInfo(@RequestParam String key) {
		log.info("searchCustomerInfo - Searching for customers with key: {}", key);
		return new ResponseEntity<>(customerService.searchCustomer(key), HttpStatus.OK);
	}

	@GetMapping("/get/status/{statusCode}")
	public ResponseEntity<List<CustomerDto>> getCustomerInfoByStatus(@PathVariable String statusCode,
			@RequestParam(required = false, defaultValue = "0") int start,
			@RequestParam(required = false, defaultValue = "0") int end, HttpServletRequest request) {
		log.info("getCustomerInfoByStatus - Fetching customers by status: {}", statusCode);
		try {
			final JwtTokenInfo jwtTokenInfo = jwtServiceUtil.getTokenInfo(request);
			return new ResponseEntity<>(customerService.getAllCustomerByStatus(statusCode, jwtTokenInfo),
					HttpStatus.OK);
		} catch (Exception e) {
			log.error("Error occurred while fetching customer information by status", e);
			return new ResponseEntity<>(Collections.emptyList(), HttpStatus.OK);
		}
	}

	@GetMapping("/get/id/{cid}")
	public ResponseEntity<CustomerDto> getCustomerById(@PathVariable String cid) {
		log.info("getCustomerById - Fetching customer with ID: {}", cid);
		return new ResponseEntity<>(customerService.getCustomerById(cid), HttpStatus.OK);
	}

	@GetMapping("/info/bot/{number}")
	public ResponseEntity<Map<String, Object>> getCustomerInfo(@PathVariable String number) {
		log.info("getCustomerInfoByStatus - Fetching customer info for mobile number: {}", number);
		return new ResponseEntity<>(customerService.getCustomerByMobile(number), HttpStatus.OK);
	}

	@GetMapping("/today/enquiry/details")
	public ResponseEntity<List<CustomerDto>> getTodayCustomerEnquiry() {
		log.info("getTodayCustomerEnquiry - Fetching today's customer enquiries");
		return new ResponseEntity<>(customerService.todayEnqiriesDetails(), HttpStatus.OK);
	}

	@DeleteMapping("/delete/{cid}")
	public ResponseEntity<Map<String, Object>> deleteCustomer(@PathVariable String cid, HttpServletRequest request) {
		log.debug("deleteCustomer - Deleting customer with ID: {}", cid);
		if (cid == null || cid.isEmpty()) {
			return FrameResponseUtil.generateResponse("Customer ID is required", HttpStatus.BAD_REQUEST);
		}
		try {
			final JwtTokenInfo jwtTokenInfo = jwtServiceUtil.getTokenInfo(request);
			final boolean isDeleted = customerService.deleteCustomer(cid, jwtTokenInfo);
			return isDeleted ? FrameResponseUtil.generateResponse(ResponseMessageUtil.DELETED, HttpStatus.OK)
					: FrameResponseUtil.generateResponse(ResponseMessageUtil.FAILED, HttpStatus.BAD_REQUEST);
		} catch (Exception e) {
			log.error("Error occurred while deleting customer", e);
			return FrameResponseUtil.generateResponse("Error occurred while deleting customer",
					HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
}