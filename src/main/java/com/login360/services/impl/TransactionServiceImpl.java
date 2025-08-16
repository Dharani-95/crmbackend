package com.login360.services.impl;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; 

import com.login360.dao.BranchRepositoryImpl;
import com.login360.dao.StudentOnboardRepositoryImpl;
import com.login360.dao.TransactionRepositoryImpl;
import com.login360.dto.DashBoardTransactionDto;
import com.login360.dto.JwtTokenInfo;
import com.login360.dto.TransactionsDto;
import com.login360.exception.CustomRuntimeException;
import com.login360.exception.RecordAlreadyExsistException;
import com.login360.model.Branch;
import com.login360.model.Customers;
import com.login360.model.StudentOnboard;
import com.login360.model.Transaction;
import com.login360.services.CustomerService;
import com.login360.services.EmailService;
import com.login360.services.TransactionService;
import com.login360.util.ConstUtil;
import com.login360.util.DateUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class TransactionServiceImpl implements TransactionService {

	private final TransactionRepositoryImpl transactionRepositoryImpl;

	private final CustomerService customerService;

	private final EmailService emailService;

	private final StudentOnboardRepositoryImpl studentOnboardRepositoryImpl;

	private final BranchRepositoryImpl branchRepositoryImpl;

	TransactionServiceImpl(TransactionRepositoryImpl transactionRepositoryImpl, CustomerService customerService,
			EmailService emailService, StudentOnboardRepositoryImpl studentOnboardRepositoryImpl,
			BranchRepositoryImpl branchRepositoryImpl) {
		this.transactionRepositoryImpl = transactionRepositoryImpl;
		this.customerService = customerService;
		this.emailService = emailService;
		this.studentOnboardRepositoryImpl = studentOnboardRepositoryImpl;
		this.branchRepositoryImpl = branchRepositoryImpl;
	}

	@Value("${email.to}")
	private String emailTo;

	@Override
	public Transaction saveOrUpdateTransaction(TransactionsDto transactionsDto) {
		log.info("saveOrUpdateTransaction {}", transactionsDto.getBranchCode());
		try {
			if (transactionsDto == null || transactionsDto.getCid() == null) {
				throw new IllegalArgumentException("Invalid transaction data");
			}
			final Transaction transaction = new Transaction();
			transaction.setCustomer(customerService.getCustomer(transactionsDto.getCid()));
			transaction.setDescription(transactionsDto.getDescription());
			transaction.setTDate(transactionsDto.getTDate());
			transaction.setPaymentStatus(transactionsDto.getPaymentStatus());
			transaction.setId(transactionsDto.getId());
			transaction.setPaymentType(transactionsDto.getPaymentType());
			transaction.setAmount(transactionsDto.getAmount());
			transaction.setRefId(transactionsDto.getRefId());
			final Branch branch = branchRepositoryImpl.findByBranchCode(transactionsDto.getBranchCode());
			transaction.setBranch(branch);
			return transactionRepositoryImpl.save(transaction);
		} catch (RecordAlreadyExsistException e) {
			log.error("Record already exists: {}", e.getMessage());
			throw new CustomRuntimeException("Transaction record already exists.");
		} catch (IllegalArgumentException e) {
			log.error("Invalid input: {}", e.getMessage());
			throw new CustomRuntimeException("Invalid transaction data provided.");
		} catch (Exception e) {
			log.error("Error saving transaction: {}", e.getMessage(), e);
			throw new CustomRuntimeException("Failed to save the transaction.");
		}
	}

	@Override
	@Transactional(readOnly = true)
	public List<TransactionsDto> getAllTransaction(JwtTokenInfo jwtTokenInfo) {
		log.info("getAllTransaction");
		try {
			final List<Transaction> listTransactions;
			if (jwtTokenInfo.getRoleCode().equals(ConstUtil.ADMIN_CODE)
					|| jwtTokenInfo.getRoleCode().equals(ConstUtil.MNG_CODE)) {
				listTransactions = transactionRepositoryImpl.findAll();
			} else {
				listTransactions = transactionRepositoryImpl.findBytDate(DateUtil.currentDate());
			}
			return listTransactions.stream().map(this::frameResponse).sorted((s1, s2) -> DateUtil
					.converStringToDate(s2.getTDate()).compareTo(DateUtil.converStringToDate(s1.getTDate()))).toList();
		} catch (Exception e) {
			log.error("Error retrieving all transactions: {}", e.getMessage(), e);
			return Collections.emptyList();
		}
	}

	@Override
	@Transactional(readOnly = true)
	public List<TransactionsDto> getTransactionByCustomer(String cid) {
		log.info("getTransactionByCustomer");
		try {
			final Customers customer = customerService.getCustomer(cid);
			final List<Transaction> transactions = transactionRepositoryImpl.findAllBycustomer(customer);
			return transactions.stream().map(this::frameResponse).sorted(Comparator.comparing(TransactionsDto::getId)
					.reversed().thenComparing(tr -> DateUtil.converStringToDate(tr.getTDate())).reversed()).toList();
		} catch (Exception e) {
			log.error("Error retrieving transactions for customer {}: {}", cid, e.getMessage(), e);
			return Collections.emptyList();
		}
	}

	@Override
	public Map<String, Object> transactionChart() {
		final Map<String, Object> chartMap = new HashMap<>();
		try {
			final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MMM-dd");
			final List<LocalDate> listDates = DateUtil.getDatesBetween(
					LocalDate.parse(DateUtil.previuos7thDate(), formatter),
					LocalDate.parse(DateUtil.currentDate(), formatter));
			final List<Double> listAmount = new ArrayList<>();
			listDates.forEach(localDate -> listAmount.add(transactionRepositoryImpl
					.findBytDateBetween(localDate.format(DateTimeFormatter.ofPattern("yyyy-MMM-dd")),
							localDate.format(DateTimeFormatter.ofPattern("yyyy-MMM-dd")))
					.stream().mapToDouble(Transaction::getAmount).sum()));
			chartMap.put("listDates", listDates);
			chartMap.put("data", listAmount);
		} catch (Exception e) {
			log.error("Error generating transaction chart: {}", e.getMessage(), e);
		}
		return chartMap;
	}

	@Override
	@Transactional(readOnly = true)
	public DashBoardTransactionDto getTransactionByDate() {
		final DashBoardTransactionDto dashBoardTransactionDto = new DashBoardTransactionDto();
		try {
			dashBoardTransactionDto.setToday(transactionRepositoryImpl.findBytDate(DateUtil.currentDate()).stream()
					.mapToDouble(Transaction::getAmount).sum());

			dashBoardTransactionDto.setWeek(
					transactionRepositoryImpl.findBytDateBetween(DateUtil.previuos7thDate(), DateUtil.currentDate())
							.stream().mapToDouble(Transaction::getAmount).sum());

			dashBoardTransactionDto.setMonth(
					transactionRepositoryImpl.findBytDateBetween(DateUtil.previuos30thDate(), DateUtil.currentDate())
							.stream().mapToDouble(Transaction::getAmount).sum());

			dashBoardTransactionDto.setYear(
					transactionRepositoryImpl.findBytDateBetween(DateUtil.previuos365thDate(), DateUtil.currentDate())
							.stream().mapToDouble(Transaction::getAmount).sum());
		} catch (Exception e) {
			log.error("Error retrieving dashboard transaction data: {}", e.getMessage(), e);
			return new DashBoardTransactionDto(0, 0, 0, 0, null);
		}
		return dashBoardTransactionDto;
	}

	@Override
	public boolean deleteTransaction(long id) {
		log.info("deleteTransaction");
		try {
			transactionRepositoryImpl.deleteById(id);
			return true;
		} catch (Exception e) {
			log.error("Error deleting transaction with ID {}: {}", id, e.getMessage(), e);
			return false;
		}
	}

	// Frame response for transaction
	@Override
	public TransactionsDto frameResponse(Transaction transaction) {
		final TransactionsDto transactionsDto = new TransactionsDto();
		transactionsDto.setId(transaction.getId());
		transactionsDto.setAmount(transaction.getAmount());
		transactionsDto.setUid(transaction.getCustomer().getAssignee().getUid());
		transactionsDto.setCid(transaction.getCustomer().getCid());
		transactionsDto.setCourse(transaction.getCustomer().getCourse().getName());
		transactionsDto.setAssigneeName(transaction.getCustomer().getAssignee().getUsername());
		transactionsDto.setMobileNumber(transaction.getCustomer().getMobileNumber());
		transactionsDto.setCustomerName(transaction.getCustomer().getName());
		transactionsDto.setDescription(transaction.getDescription());
		transactionsDto.setPaymentStatus(transaction.getPaymentStatus());
		transactionsDto.setPaymentType(transaction.getPaymentType());
		transactionsDto.setRefId(transaction.getRefId());
		transactionsDto.setTDate(transaction.getTDate());
		transactionsDto.setColor(transaction.getCustomer().getAssignee().getColor());
		if (transaction.getLastModifiedDate() != null) {
			transactionsDto.setUpdatedDate(DateUtil.formatStringDate(transaction.getLastModifiedDate()));
		}
		if (transaction.getBranch() != null) {
			transactionsDto.setBranchCode(transaction.getBranch().getBranchCode());
			transactionsDto.setBranchName(transaction.getBranch().getBranchCode());
		}
		transactionsDto.setUpdatedBy(transaction.getLastModifiedBy());
		final List<StudentOnboard> lisOnboards = studentOnboardRepositoryImpl.findBycustomer(transaction.getCustomer());
		transactionsDto.setBillNo(!lisOnboards.isEmpty() ? lisOnboards.get(0).getBillNumber() : "");
		return transactionsDto;
	}

	@Override
	@Transactional(readOnly = true)
	public DashBoardTransactionDto getTransactionByDay() {
		final DashBoardTransactionDto dashBoardTransactionDto = new DashBoardTransactionDto();
		try {
			dashBoardTransactionDto.setToday(transactionRepositoryImpl.findBytDate(DateUtil.currentDate()).stream()
					.mapToDouble(Transaction::getAmount).sum());

			dashBoardTransactionDto.setWeek(
					transactionRepositoryImpl.findBytDateBetween(DateUtil.previuos7thDate(), DateUtil.currentDate())
							.stream().mapToDouble(Transaction::getAmount).sum());

			dashBoardTransactionDto.setMonth(
					transactionRepositoryImpl.findBytDateBetween(DateUtil.previuos30thDate(), DateUtil.currentDate())
							.stream().mapToDouble(Transaction::getAmount).sum());

			dashBoardTransactionDto.setYear(
					transactionRepositoryImpl.findBytDateBetween(DateUtil.previuos365thDate(), DateUtil.currentDate())
							.stream().mapToDouble(Transaction::getAmount).sum());

			return dashBoardTransactionDto;

		} catch (Exception e) {
			log.error(e.getMessage());
			return new DashBoardTransactionDto(0, 0, 0, 0, null);
		}
	}

	@Override
	@Transactional(readOnly = true)
	public DashBoardTransactionDto getTransactionByToday() {
		final DashBoardTransactionDto dashBoardTransactionDto = new DashBoardTransactionDto();
		try {
			final List<Transaction> transactionsToday = transactionRepositoryImpl.findBytDate(DateUtil.currentDate());
			final List<TransactionsDto> todayCustomerDetails = transactionsToday.stream().map(this::frameResponse)
					.toList();
			dashBoardTransactionDto.setTodayCustomer(todayCustomerDetails);
			final StringBuilder headers = new StringBuilder("<html><body><h2>Payment Report</h2>");
			headers.append("<table width='100%' border='1' align='center' style='border-collapse: collapse;'>")
					.append("<tr align='center' style='background-color:#FF7B19;color:#fff'>")
					.append("<td width='5%'><b>S.No</b></td>").append("<td><b>Customer Name</b></td>")
					.append("<td><b>Reference Id</b></td>").append("<td><b>Payment Status</b></td>")
					.append("<td><b>Payment Type</b></td>").append("<td><b>Transaction Date</b></td>")
					.append("<td><b>Branch</b></td>").append("<td><b>Amount</b></td>").append("</tr>");
			int serialNumber = 1;
			for (TransactionsDto transactionDto : todayCustomerDetails) {
				headers.append("<tr align='center'>").append("<td align='center'>" + serialNumber + "</td>")
						.append("<td align='left'>" + transactionDto.getCustomerName() + "</td>")
						.append("<td>" + transactionDto.getRefId() + "</td>")
						.append("<td>" + transactionDto.getPaymentStatus() + "</td>")
						.append("<td>" + transactionDto.getPaymentType() + "</td>")
						.append("<td>" + transactionDto.getTDate() + "</td>")
						.append("<td>" + transactionDto.getBranchName() + "</td>")
						.append("<td>" + transactionDto.getAmount() + "</td>").append("</tr>");
				serialNumber++;
			}
			headers.append("</table></body></html>");
			emailService.email(headers.toString(), emailTo);
		} catch (Exception e) {
			log.error(e.getMessage());
			return new DashBoardTransactionDto();
		}

		return dashBoardTransactionDto;
	}

}
