package com.login360.services;

import java.io.ByteArrayOutputStream;
import java.util.List;
import com.login360.dto.CrmSearchDto;
import com.login360.dto.CustomerDto;

import jakarta.servlet.http.HttpServletResponse;

public interface CrmReportService {

	List<CustomerDto> searchCustomersDetails(CrmSearchDto crmSearchDto);

	ByteArrayOutputStream downloadCrmReport(CrmSearchDto crmSearchDto, HttpServletResponse response);

	ByteArrayOutputStream downloadCrmReportAsPdf(CrmSearchDto crmSearchDto, HttpServletResponse response);

}
