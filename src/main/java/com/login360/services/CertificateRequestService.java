package com.login360.services;

import java.util.List;

import com.login360.dto.CertificateRequestDto;
import com.login360.model.CertificateRequest.CertificateStatus;

public interface CertificateRequestService {

	CertificateRequestDto saveCertificateRequest(CertificateRequestDto dto);

	CertificateRequestDto getRequestById(Long id);

	List<CertificateRequestDto> getAllRequests();

	CertificateRequestDto updateCertificateStatus(Long id, CertificateStatus status);

	List<CertificateRequestDto> getRequestsByStatus(String status);

}
