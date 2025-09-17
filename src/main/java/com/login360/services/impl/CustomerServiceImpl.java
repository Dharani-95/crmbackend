package com.login360.services.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.login360.dao.AssigneeChangeRepositoryImpl;
import com.login360.dao.CustomerRepositoryImpl;
import com.login360.dao.FollowupRepositoryImpl;
import com.login360.dao.RemainderRepositoryImpl;
import com.login360.dao.StudentAttendanceInfoRepositoryImpl;
import com.login360.dao.StudentOnboardRepositoryImpl;
import com.login360.dao.TransactionRepositoryImpl;
import com.login360.dto.CustomerDto;
import com.login360.dto.JwtTokenInfo;
import com.login360.dto.ProgressDto;
import com.login360.exception.CustomRuntimeException;
import com.login360.exception.RecordAlreadyExsistException;
import com.login360.exception.RecordNotFoundException;
import com.login360.model.AppUsers;
import com.login360.model.AssigneeChange;
import com.login360.model.Courses;
import com.login360.model.Customers;
import com.login360.model.Followup;
import com.login360.model.Status;
import com.login360.model.StudentOnboard;
import com.login360.model.Transaction;
import com.login360.services.AppUserServices;
import com.login360.services.BranchService;
import com.login360.services.CoursesService;
import com.login360.services.CustomerService;
import com.login360.services.FresherOrExprienceService;
import com.login360.services.LeadsService;
import com.login360.services.StatusService;
import com.login360.util.ConstUtil;
import com.login360.util.DateUtil;
import com.login360.util.ExceptionMessageUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class CustomerServiceImpl implements CustomerService {

	private final CustomerRepositoryImpl customerRepositoryImpl;
	private final CoursesService coursesService;
	private final FresherOrExprienceService fresherOrExprienceService;
	private final AppUserServices appUserServices;
	private final LeadsService leadsService;
	private final StatusService statusService;
	private final BranchService branchService;
	private final FollowupRepositoryImpl followupRepositoryImpl;
	private final RemainderRepositoryImpl remainderRepositoryImpl;
	private final TransactionRepositoryImpl transactionRepositoryImpl;
	private final AssigneeChangeRepositoryImpl assigneeChangeRepositoryImpl;
	private final StudentOnboardRepositoryImpl studentOnboardRepositoryImpl;
	private final StudentAttendanceInfoRepositoryImpl studentAttendanceInfoRepositoryImpl;

	public CustomerServiceImpl(CustomerRepositoryImpl customerRepository, CoursesService coursesService,
			FresherOrExprienceService fresherOrExprienceService, AppUserServices appUserServices,
			LeadsService leadsService, StatusService statusService, BranchService branchService,
			FollowupRepositoryImpl followupRepositoryImpl, RemainderRepositoryImpl remainderRepositoryImpl,
			TransactionRepositoryImpl transactionRepositoryImpl,
			AssigneeChangeRepositoryImpl assigneeChangeRepositoryImpl,
			StudentOnboardRepositoryImpl studentOnboardRepositoryImpl,
			StudentAttendanceInfoRepositoryImpl studentAttendanceInfoRepositoryImpl) {
		this.customerRepositoryImpl = customerRepository;
		this.coursesService = coursesService;
		this.fresherOrExprienceService = fresherOrExprienceService;
		this.appUserServices = appUserServices;
		this.leadsService = leadsService;
		this.statusService = statusService;
		this.branchService = branchService;
		this.followupRepositoryImpl = followupRepositoryImpl;
		this.remainderRepositoryImpl = remainderRepositoryImpl;
		this.transactionRepositoryImpl = transactionRepositoryImpl;
		this.assigneeChangeRepositoryImpl = assigneeChangeRepositoryImpl;
		this.studentOnboardRepositoryImpl = studentOnboardRepositoryImpl;
		this.studentAttendanceInfoRepositoryImpl = studentAttendanceInfoRepositoryImpl;
	}

	@Override
	public Customers createOrUpdateCustomer(CustomerDto customerDto, JwtTokenInfo jwtTokenInfo) {
		log.info("createOrUpdateCustomer");
		try {
			final Customers customers = prepareCustomer(customerDto);
			setCustomerAssociations(customerDto, customers);
			return customerRepositoryImpl.save(customers);
		} catch (RecordAlreadyExsistException ex) {
			log.error("Record Already Exists: {}", ex.getMessage());
			throw ex;
		} catch (Exception ex) {
			log.error("Error saving customer: {}", ex.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.CUSTOMER_DETAILS_SAVE_FAILED);
		}
	}

	private Customers prepareCustomer(CustomerDto customerDto) {
		Customers customers = new Customers();
		if (customerDto.getId() == 0) {
			customers.setCid(UUID.randomUUID().toString());
			validateUniqueMobileNumber(customerDto.getMobileNumber());
		} else {
			customers = customerRepositoryImpl.findByid(customerDto.getId());
		}
		customers.setName(customerDto.getName());
		customers.setMobileNumber(customerDto.getMobileNumber());
		customers.setGender(customerDto.getGender());
		customers.setLocation(customerDto.getLocation());
		customers.setClassType(customerDto.getClassType());
		customers.setPassedOutYear(customerDto.getPassedOutYear());
		customers.setPriority(customerDto.getPriority());
		customers.setQualification(customerDto.getQualification());
		customers.setDepartment(customerDto.getDepartment());
		customers.setEmailId(customerDto.getEmailId());
		customers.setJoinDate(customerDto.getJoinDate());
		customers.setCompleteDate(customerDto.getCompleteDate());
		customers.setProfile(customerDto.getProfile());
		return customers;
	}

	private void validateUniqueMobileNumber(String mobileNumber) {
		final Customers checkMobileNumber = customerRepositoryImpl.findByMobileNumber(mobileNumber);
		if (checkMobileNumber != null) {
			throw new RecordAlreadyExsistException(ExceptionMessageUtil.MOBILE_NUMBER_ALREADY_EXISTS);
		}
	}

	private void setCustomerAssociations(CustomerDto customerDto, Customers customers) {
		customers.setCourse(coursesService.getCource(customerDto.getCourseCode()));
		customers.setEnquiryDate(customerDto.getEnquiryDate());
		customers.setFresherOrExprience(
				fresherOrExprienceService.getFresherOrExprience(customerDto.getFresherOrExprienceCode()));
		customers.setAssignee(appUserServices.getAppUserById(customerDto.getAssigneeId()));
		customers.setReporting(appUserServices.getAppUserById(customerDto.getReportingId()));
		customers.setLeads(leadsService.getLead(customerDto.getLeadsCode()));
		customers.setStatus(statusService.getByStatusCode(customerDto.getStatusCode()));
		customers.setBranch(branchService.getByBranchCode(customerDto.getBranchCode()));
	}

	@Override
	@Transactional(readOnly = true)
	public List<CustomerDto> getAllCustomer() {
		log.info("getAllCustomer");
		try {
			return customerRepositoryImpl.findAll().stream().map(this::generateCustomerDetails).toList();
		} catch (DataAccessException e) {
			log.error("Database error: {}", e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.DATABASE_ERROR);
		} catch (Exception e) {
			log.error("Unexpected error: {}", e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.UNEXPECTED_ERROR);
		}
	}

	@Transactional(readOnly = true)
	@Override
	public List<CustomerDto> getAllCustomerByStatus(String statusCode, JwtTokenInfo jwtTokenInfo) {
		log.info("getAllCustomerByStatus");
		log.debug("Status code {}:", statusCode);
		Stream<Customers> lisCustomers = null;
		try {
			final Status status = statusService.getByStatusCode(statusCode);
			final Date[] dates = DateUtil.previuos3MonthDate();
			if (jwtTokenInfo.getRoleCode().equalsIgnoreCase(ConstUtil.ADMIN_CODE)) {
				lisCustomers = customerRepositoryImpl.streamAllByStatusAndLastModifiedDate(status, dates[0], dates[1]);
			} else {
				final AppUsers appUser = appUserServices.getAppUserById(jwtTokenInfo.getUid());
				final AssigneeChange assigneeChange = assigneeChangeRepositoryImpl
						.findByassigneeToAndAssignDate(appUser, DateUtil.currentDate());
				if (assigneeChange != null && assigneeChange.getStatus().contains(statusCode)) {
					lisCustomers = customerRepositoryImpl.findAllByMultipleAssigneesAndDateRange(status,
							Arrays.asList(assigneeChange.getAssigneeFrom(), assigneeChange.getAssigneeTo()), dates[0],
							dates[1]);
				} else {
					lisCustomers = customerRepositoryImpl.findAllByStatusAndAssigneeAndLastModifiedDate(status, appUser,
							dates[0], dates[1]);
				}
			}
		
			return lisCustomers
					.parallel().map(this::generateCustomerDetails).sorted(Comparator
							.comparing(c -> DateUtil.converStringToDate(c.getEnquiryDate()), Comparator.reverseOrder()))
					.toList();
		} catch (Exception e) {
			log.error("Error fetching customer data: {}", e.getMessage());
			return Collections.emptyList();
		} finally {
			if (lisCustomers != null) {
				lisCustomers.close(); // Close the stream
			}
		}

	}

	@Override
	@Transactional(readOnly = true)
	public Customers getCustomer(String cid) {
		log.debug("Fetching customer with cid: {}", cid);
		try {
			final Customers customer = customerRepositoryImpl.findBycid(cid);
			if (customer == null) {
				log.warn("Customer not found for cid: {}", cid);
				throw new RecordNotFoundException(ExceptionMessageUtil.CUSTOMER_NOT_FOUND);
			}
			return customer;
		} catch (RecordNotFoundException e) {
			log.error("Customer with cid: {} not found", cid);
			throw e;
		} catch (Exception e) {
			log.error("Unable to process request for customer with cid: {} due to error: {}", cid, e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.UNABLE_TO_PROCESS);
		}
	}

	@Override
	public CustomerDto generateCustomerDetails(Customers customers) {
		final CustomerDto customerDto = new CustomerDto(customers.getId(), customers.getCid(), customers.getName(),
				customers.getMobileNumber(), customers.getEnquiryDate(), customers.getPriority(),
				customers.getQualification(), customers.getDepartment(), customers.getGender(),
				customers.getClassType(), customers.getLocation(), customers.getJoinDate(), customers.getCompleteDate(),
				customers.getEmailId(), customers.getStatus().getCode(), customers.getStatus().getName(),
				customers.getCourse().getCode(), customers.getCourse().getName(),
				customers.getFresherOrExprience().getCode(), customers.getFresherOrExprience().getName(),
				customers.getLeads().getCode(), customers.getLeads().getName(),
				customers.getBranch() != null ? customers.getBranch().getBranchCode() : null,
				customers.getBranch() != null ? customers.getBranch().getBranchName() : null,
				customers.getAssignee().getUid(), customers.getAssignee().getUsername(),
				customers.getAssignee().getColor(), customers.getReporting().getUid(),
				customers.getReporting().getUsername(), customers.getReporting().getColor(),
				customers.getCreationDate() != null ? DateUtil.formatStringDate(customers.getCreationDate()) : null,
				customers.getLastModifiedDate() != null ? DateUtil
						.formatStringDate(customers.getLastModifiedDate()) : null,
				customers.getCreatedBy(), customers.getLastModifiedBy(),
				"joined".equalsIgnoreCase(customers.getStatus().getName())
						|| "completed".equalsIgnoreCase(customers.getStatus().getName()) ? customers.getProfile()
								: null,
				customers.getPassedOutYear());
		final Followup followup = followupRepositoryImpl.getCustomerLastFollowup(customers);
		customerDto.setLastFollowup(followup != null ? followup.getFcontent() : "");
		final List<Transaction> transactions = transactionRepositoryImpl.findAllBycustomer(customers);
		if (!transactions.isEmpty()) {
			double totalAmount = transactions.stream().mapToDouble(Transaction::getAmount).sum();
			customerDto.setTotalFees(customers.getCourse().getFees());
			customerDto.setPendingFees(customerDto.getTotalFees() - totalAmount);
			customerDto.setAmount(totalAmount);
			customerDto.setPaymentStatus(transactions.stream().map(Transaction::getPaymentStatus).distinct()
					.collect(Collectors.joining(", ")));
		}
		return customerDto;
	}

	@Override
	@Transactional(readOnly = true)
	public CustomerDto getCustomerById(String cid) {
		log.debug("getCustomerById {}", cid);
		try {
			final Customers customer = customerRepositoryImpl.findBycid(cid);
			if (customer == null) {
				throw new RecordNotFoundException(ExceptionMessageUtil.CUSTOMER_NOT_FOUND);
			}
			return generateCustomerDetails(customer);
		} catch (RecordNotFoundException e) {
			log.error("Record not found: {}", e.getMessage());
			throw new CustomRuntimeException(e.getMessage());
		} catch (Exception e) {
			log.error("Unable to process request: {}", e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.UNABLE_TO_PROCESS);
		}
	}

	@Override
	public long todayEnqiries() {
		log.info("todayEnqiries");
		try {
			return customerRepositoryImpl.findByEnquiryDate(DateUtil.currentDate()).size();
		} catch (Exception e) {
			log.error("Error fetching today's enquiries: {}", e.getMessage());
			return 0;
		}
	}

	@Override
	@Transactional(readOnly = true)
	public long totalJoiners() {
		log.info("totalJoiners");
		try {
			final Status status = statusService.getByStatusCode(ConstUtil.STATUS_CODE);
			return customerRepositoryImpl.findAllBystatus(status).count();
		} catch (Exception e) {
			log.error("Error fetching total joiners: {}", e.getMessage());
			return 0;
		}
	}

	@Override
	@Transactional(readOnly = true)
	public List<ProgressDto> getCRMProgress() {
		log.info("getCRMProgress");
		try {
			final List<Status> statuses = statusService.getStatus();
			final List<ProgressDto> progressDtos = new ArrayList<>(statuses.size());
			statuses.forEach(status -> {
				final long count = customerRepositoryImpl.findAllBystatus(status).count();
				progressDtos.add(new ProgressDto(status.getName(), count));
			});
			return progressDtos;
		} catch (Exception e) {
			log.error("Error fetching CRM progress: {}", e.getMessage());
			return Collections.emptyList();
		}
	}

	@Override
	@Transactional(readOnly = true)
	public List<ProgressDto> getCourseEnquiryRatio() {
		log.info("getCourseEnquiryRatio");
		try {
			final List<Courses> courses = coursesService.getAll();
			final List<ProgressDto> progressDtos = new ArrayList<>(courses.size());
			courses.forEach(course -> {
				final long count = customerRepositoryImpl.findAllBycourse(course).size();
				progressDtos.add(new ProgressDto(course.getName(), count));
			});
			return progressDtos;
		} catch (Exception e) {
			log.error("Error fetching course enquiry ratio: {}", e.getMessage());
			return Collections.emptyList(); // Return empty list instead of new ArrayList
		}
	}

	@Override
	public long totalCustomers() {
		log.info("totalCustomers");
		try {
			return customerRepositoryImpl.findAll().size();
		} catch (Exception e) {
			log.error("Error fetching total customers: {}", e.getMessage());
			return 0;
		}
	}

	@Override
	public List<CustomerDto> todayEnqiriesDetails() {
		log.info("todayEnqiriesDetails");
		try {
			return customerRepositoryImpl.findByEnquiryDate(DateUtil.currentDate()).stream()
					.map(this::generateCustomerDetails).toList();
		} catch (Exception e) {
			log.error("Error fetching today's enquiry details: {}", e.getMessage());
			return Collections.emptyList();
		}
	}

	@Transactional
	@Override
	public boolean deleteCustomer(String cid, JwtTokenInfo jwtToken) {
		log.info("deleteCustomer");
		try {
			final Customers customers = customerRepositoryImpl.findBycid(cid);
			if (customers == null) {
				log.error("Customer not found: {}", cid);
				return false;
			}
			return removeCustomer(customers, jwtToken);
		} catch (Exception e) {
			log.error("Error deleting customer {}: {}", cid, e.getMessage());
			return false;
		}
	}

	private boolean removeCustomer(Customers customers, JwtTokenInfo jwtToken) {
		try {
			followupRepositoryImpl.deleteBycustomer(customers);
			remainderRepositoryImpl.deleteBycustomer(customers);
			transactionRepositoryImpl.deleteBycustomer(customers);
			studentOnboardRepositoryImpl.deleteBycustomer(customers);
			customerRepositoryImpl.deleteBycid(customers.getCid());
			return true;
		} catch (Exception e) {
			log.error("Error during customer removal: {}", e.getMessage());
			return false;
		}
	}

	@Override
	public List<CustomerDto> searchCustomer(String key) {
		log.info("searchCustomer with key: {}", key);
		try {
			return customerRepositoryImpl
					.findTop20ByMobileNumberContainingIgnoreCaseOrNameContainingIgnoreCase(key, key).stream()
					.map(this::generateCustomerDetails).toList();
		} catch (Exception e) {
			log.error("Error searching for customer with key: {}", key, e.getMessage());
			return Collections.emptyList();
		}
	}

	@Override
	@Transactional(readOnly = true)
	public Map<String, Object> getCustomerByMobile(String number) {
		final Map<String, Object> listInfo = new HashMap<>();
		try {
			final Customers customer = customerRepositoryImpl.findByMobileNumber(number);
			if (customer != null) {
				listInfo.put("customer", generateCustomerDetails(customer));
				listInfo.put("transaction", transactionRepositoryImpl.findAllBycustomer(customer));
				final List<StudentOnboard> listOnboard = studentOnboardRepositoryImpl.findBycustomer(customer);
				listInfo.put("batches", listOnboard);
				listOnboard.forEach(onboard -> listInfo.put("attendance-" + onboard.getBatch().getId(),
						studentAttendanceInfoRepositoryImpl.findBybatch(onboard.getBatch())));
			} else {
				listInfo.put("customer", "Not found");
			}
		} catch (Exception e) {
			log.error("Error fetching customer by mobile {}: {}", number, e.getMessage());
			listInfo.put("customer", "Not found");
		}
		return listInfo;
	}

}
