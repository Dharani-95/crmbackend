package com.login360.services.impl;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.jxls.common.Context;
import org.jxls.util.JxlsHelper;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
// import org.springframework.transaction.annotation.Transactional; 

import com.login360.dao.StudentAttendanceRepositoryImpl;
import com.login360.dao.StudentOnboardRepositoryImpl;
import com.login360.dao.TransactionRepositoryImpl;
import com.login360.dto.StudentAttRepotDto;
import com.login360.dto.StudentSearchDto;
import com.login360.exception.CustomRuntimeException;
import com.login360.exception.ReportGenerationException;
import com.login360.model.StudentAttendance;
import com.login360.model.StudentOnboard;
import com.login360.model.Transaction;
import com.login360.services.BatchesService;
import com.login360.services.StudentReportService;
import com.login360.spec.StudentReportSpecification;

import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class StudentReportServiceImpl implements StudentReportService {

	private final StudentAttendanceRepositoryImpl studentAttendanceRepositoryImpl;
	private final StudentOnboardRepositoryImpl studentOnboardRepositoryImpl;
	private final BatchesService batchesService;
	private final TransactionRepositoryImpl transactionRepositoryImpl;

	public StudentReportServiceImpl(StudentAttendanceRepositoryImpl studentAttendanceRepositoryImpl,
			StudentOnboardRepositoryImpl studentOnboardRepositoryImpl, BatchesService batchesService,
			TransactionRepositoryImpl transactionRepositoryImpl) {
		this.studentAttendanceRepositoryImpl = studentAttendanceRepositoryImpl;
		this.studentOnboardRepositoryImpl = studentOnboardRepositoryImpl;
		this.batchesService = batchesService;
		this.transactionRepositoryImpl = transactionRepositoryImpl;
	}

	@Override
	public List<StudentAttRepotDto> searchStudentAttendanceDetails(StudentSearchDto studentSearchDto) {
		try {
			final Specification<StudentAttendance> spec = StudentReportSpecification.filterByCriteria(studentSearchDto);
			final List<StudentAttendance> attendances = studentAttendanceRepositoryImpl.findAll(spec);
			final List<StudentOnboard> onboardStudents = studentOnboardRepositoryImpl
					.findBybatch(batchesService.getBatch(studentSearchDto.getBatch()));
			return onboardStudents.stream()
					.map(student -> frameAttendanceReport(student, filterAttendancesForStudent(attendances, student)))
					.toList();
		} catch (Exception e) {
			log.error("Error occurred while fetching student attendance details: {}", e.getMessage());
			return new ArrayList<>();
		}
	}

	@Override
	public ByteArrayOutputStream downloadStudentReport(StudentSearchDto studentSearchDto,
			HttpServletResponse response) {
		log.info("downloadStudentReport");
		try {
			final Specification<StudentAttendance> spec = StudentReportSpecification.filterByCriteria(studentSearchDto);
			final List<StudentAttendance> attendances = studentAttendanceRepositoryImpl.findAll(spec);
			final List<StudentOnboard> onboardStudents = studentOnboardRepositoryImpl
					.findBybatch(batchesService.getBatch(studentSearchDto.getBatch()));
			final List<StudentAttRepotDto> reportDtos = onboardStudents.stream()
					.map(student -> frameAttendanceReport(student, filterAttendancesForStudent(attendances, student)))
					.toList();
			return generateReport(reportDtos, studentSearchDto);
		} catch (ReportGenerationException e) {
			log.error("Error generating the report: {}", e.getMessage());
			throw e;
		} catch (Exception e) {
			log.error("Error occurred while downloading the student report: {}", e.getMessage());
			throw new CustomRuntimeException("Error generating the report");
		}
	}

	private List<StudentAttendance> filterAttendancesForStudent(List<StudentAttendance> attendances,
			StudentOnboard student) {
		return attendances.stream().filter(att -> att.getStudentOnboard().getId() == student.getId())
				.toList();
	}

	private ByteArrayOutputStream generateReport(List<StudentAttRepotDto> studentList, StudentSearchDto searchDto) {
		log.info("generateReport");
		try (InputStream is = getClass().getClassLoader().getResourceAsStream("templates/student_report.xls")) {
			if (is == null) {
				log.error("Report template not found");
				throw new ReportGenerationException("Report template not found");
			}
			try (ByteArrayOutputStream os = new ByteArrayOutputStream()) {
				final Context context = new Context();
				context.putVar("student", studentList);
				context.putVar("key", searchDto);
				JxlsHelper.getInstance().processTemplate(is, os, context);
				return os;
			}
		} catch (IOException e) {
			log.error("I/O error during report generation: {}", e.getMessage());
			throw new ReportGenerationException("Failed to process the report template");
		} catch (Exception e) {
			log.error("Unexpected error during report generation: {}", e.getMessage());
			throw new ReportGenerationException("Unexpected error during report generation");
		}
	}

	private StudentAttRepotDto frameAttendanceReport(StudentOnboard student, List<StudentAttendance> attendances) {
		final StudentAttRepotDto reportDto = new StudentAttRepotDto();
		reportDto.setCid(student.getCustomer().getCid());
		reportDto.setId(student.getId());
		reportDto.setMobileNumber(student.getCustomer().getMobileNumber());
		reportDto.setStudentName(student.getCustomer().getName());
		reportDto.setBillNumber(student.getBillNumber());
		reportDto.setLocation(student.getCustomer().getLocation());
		final List<Transaction> transactions = transactionRepositoryImpl.findAllBycustomer(student.getCustomer());
		reportDto.setAmount(transactions.stream().mapToDouble(Transaction::getAmount).sum());
		reportDto.setPaymentStatus(
				transactions.stream().map(Transaction::getPaymentStatus).collect(Collectors.joining(", ")));
		reportDto.setTotalAbsent(attendances.stream().filter(att -> !att.isAttendance()).count());
		reportDto.setTotalPresent(attendances.stream().filter(StudentAttendance::isAttendance).count());
		return reportDto;
	}

}
