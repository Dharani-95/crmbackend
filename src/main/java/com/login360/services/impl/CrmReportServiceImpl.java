package com.login360.services.impl;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import org.jxls.common.Context;
import org.jxls.util.JxlsHelper;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; 

import com.login360.dao.CustomerRepositoryImpl;
import com.login360.dto.CrmSearchDto;
import com.login360.dto.CustomerDto;
import com.login360.exception.CustomRuntimeException;
import com.login360.model.Customers;
import com.login360.services.CrmReportService;
import com.login360.services.CustomerService;
import com.login360.spec.CustomersSpecification;

import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class CrmReportServiceImpl implements CrmReportService {

	private final CustomerRepositoryImpl customerRepositoryImpl;
	private final CustomerService customerService;

	public CrmReportServiceImpl(CustomerRepositoryImpl customerRepositoryImpl, CustomerService customerService) {
		this.customerRepositoryImpl = customerRepositoryImpl;
		this.customerService = customerService;
	}

	@Override
	public List<CustomerDto> searchCustomersDetails(CrmSearchDto crmSearchDto) {
		log.info("searchCustomersDetails");
		try {
			final Specification<Customers> spec = CustomersSpecification.filterByCriteria(crmSearchDto);
			return getCustomerDetails(spec);
		} catch (Exception e) {
			log.error("Error searching customer details: {}", e.getMessage());
			return new ArrayList<>();
		}
	}

	@Override
	public ByteArrayOutputStream downloadCrmReport(CrmSearchDto crmSearchDto, HttpServletResponse response) {
		log.info("downloadCrmReport");
		try {
			final Specification<Customers> spec = CustomersSpecification.filterByCriteria(crmSearchDto);
			final List<CustomerDto> customersList = getCustomerDetails(spec);
			return generateReport(customersList, crmSearchDto);
		} catch (Exception e) {
			log.error("Error downloading CRM report: {}", e.getMessage());
			throw new CustomRuntimeException("Error downloading CRM report: " + e.getMessage());
		}
	}

	@Override
	public ByteArrayOutputStream downloadCrmReportAsPdf(CrmSearchDto crmSearchDto, HttpServletResponse response) {
		log.info("downloadCrmReportPdf");
		try {
			final Specification<Customers> spec = CustomersSpecification.filterByCriteria(crmSearchDto);
			final List<CustomerDto> customersList = getCustomerDetails(spec);
			return generateReportPdf(customersList, crmSearchDto);
		} catch (Exception e) {
			log.error("Error downloading CRM PDF report: {}", e.getMessage());
			throw new CustomRuntimeException("Error downloading CRM PDF report: " + e.getMessage());
		}
	}
	@Transactional(readOnly = true)
	private List<CustomerDto> getCustomerDetails(Specification<Customers> spec) {
		try {
			return customerRepositoryImpl.findAll(spec).stream().map(customerService::generateCustomerDetails).toList();
		} catch (Exception e) {
			log.error("Error fetching customer details: {}", e.getMessage());
			throw new CustomRuntimeException("Error fetching customer details: " + e.getMessage());
		}
	}

	private ByteArrayOutputStream generateReport(List<CustomerDto> customersList, CrmSearchDto crmSearchDto) {
		log.info("generateReport");
		return generateReportTemplate("templates/crm_report.xls", customersList, crmSearchDto);
	}

	private ByteArrayOutputStream generateReportPdf(List<CustomerDto> customersList, CrmSearchDto crmSearchDto) {
		log.info("generateReportPdf");
		return generateReportTemplate("templates/example.pdf", customersList, crmSearchDto);
	}

	private ByteArrayOutputStream generateReportTemplate(String templatePath, List<CustomerDto> customersList,
			CrmSearchDto crmSearchDto) {
		try (InputStream is = getClass().getClassLoader().getResourceAsStream(templatePath);
				ByteArrayOutputStream os = new ByteArrayOutputStream()) {
			if (is == null) {
				final String errorMessage = "Template file not found at path: " + templatePath;
				log.error(errorMessage);
				throw new CustomRuntimeException(errorMessage);
			}
			final Context context = new Context();
			context.putVar("customers", customersList);
			context.putVar("key", crmSearchDto);
			JxlsHelper.getInstance().processTemplate(is, os, context);

			return os;
		} catch (IOException e) {
			log.error("Error while reading template or writing to output stream: {}", e.getMessage(), e);
			throw new CustomRuntimeException("Error generating report due to IO exception: " + e.getMessage());
		} catch (Exception e) {
			log.error("Unexpected error generating report: {}", e.getMessage(), e);
			throw new CustomRuntimeException("Unexpected error generating report: " + e.getMessage());
		}
	}

}
