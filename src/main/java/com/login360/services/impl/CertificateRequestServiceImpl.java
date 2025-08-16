package com.login360.services.impl;

import java.util.Date;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; 
import org.springframework.web.server.ResponseStatusException;

import com.login360.dao.CertificateRequestRepositoryImpl;
import com.login360.dao.CustomerRepositoryImpl;
import com.login360.dto.CertificateRequestDto;
import com.login360.model.CertificateRequest;
import com.login360.model.CertificateRequest.CertificateStatus;
import com.login360.model.Courses;
import com.login360.model.Customers;
import com.login360.services.CertificateRequestService;
import com.login360.services.CoursesService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class CertificateRequestServiceImpl implements CertificateRequestService {

	private final CertificateRequestRepositoryImpl certificateRequestRepositoryImpl;
	private final CoursesService coursesService;
	private final CustomerRepositoryImpl customerRepositoryImpl;

	public CertificateRequestServiceImpl(CertificateRequestRepositoryImpl certificateRequestRepositoryImpl,
			CoursesService coursesService, CustomerRepositoryImpl customerRepositoryImpl) {
		this.certificateRequestRepositoryImpl = certificateRequestRepositoryImpl;
		this.coursesService = coursesService;
		this.customerRepositoryImpl = customerRepositoryImpl;
	}

	@Override
	public CertificateRequestDto saveCertificateRequest(CertificateRequestDto dto) {
		try {
			final Customers customers = customerRepositoryImpl.findByMobileNumber(dto.getMobileNumber());
			final CertificateRequest request = new CertificateRequest();
			request.setName(dto.getName());
			request.setMobileNumber(dto.getMobileNumber());
			request.setCustomer(customers);
			request.setFatherName(dto.getFatherName());
			final Courses courses = coursesService.getCource(dto.getCourseCode());
			request.setCourse(courses);
			request.setProfile(dto.getProfile());
			request.setStartDate(dto.getStartDate());
			request.setEndDate(dto.getEndDate());
			request.setBatchTimings(dto.getBatchTimings());
			request.setProjectTitle(dto.getProjectTitle());
			request.setGitUrl(dto.getGitUrl());
			request.setProjectUrl(dto.getProjectUrl());
			request.setStatus(dto.getStatus() != null ? dto.getStatus() : CertificateStatus.APPLY);
			request.setRecipt(dto.getRecipt());
			request.setRequestDate(dto.getRequestDate() != null ? dto.getRequestDate() : new Date());
			final CertificateRequest savedRequest = certificateRequestRepositoryImpl.save(request);
			log.info("Certificate request saved successfully with ID: {}", savedRequest.getId());

			return convertToDTO(savedRequest);
		} catch (Exception e) {
			log.error("Error while saving certificate request: {}", e.getMessage());
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Failed to save certificate request",
					e);
		}
	}

	@Override
	@Transactional(readOnly = true)
	public List<CertificateRequestDto> getAllRequests() {
		try {
			final List<CertificateRequest> requests = certificateRequestRepositoryImpl.findAll();
			log.info("Fetched {} certificate requests", requests.size());
			return requests.stream().map(this::convertToDTO).toList();
		} catch (Exception e) {
			log.error("Error while fetching certificate requests: {}", e.getMessage());
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Failed to fetch certificate requests",
					e);
		}
	}

	@Override
	@Transactional(readOnly = true)
	public List<CertificateRequestDto> getRequestsByStatus(String status) {
		try {
			final List<CertificateRequest> requests = certificateRequestRepositoryImpl
					.findByStatusOrderByRequestDateDesc(status);
			log.info("Fetched {} certificate requests with status: {}", requests.size(), status);
			return requests.stream().map(this::convertToDTO).toList();
		} catch (Exception e) {
			log.error("Error fetching certificate requests by status: {}", e.getMessage());
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
					"Failed to fetch certificate requests by status", e);
		}
	}

	@Override
	@Transactional(readOnly = true)
	public CertificateRequestDto getRequestById(Long id) {
		try {
			final CertificateRequest request = certificateRequestRepositoryImpl.findById(id).orElseThrow(() -> {
				log.warn("Certificate request not found with ID: {}", id);
				return new ResponseStatusException(HttpStatus.NOT_FOUND, "Certificate request not found");
			});

			log.info("Fetched certificate request with ID: {}", id);
			return convertToDTO(request);
		} catch (ResponseStatusException e) {
			throw e; // Pass-through known exception
		} catch (Exception e) {
			log.error("Error while fetching certificate request with ID {}: {}", id, e.getMessage());
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Failed to fetch certificate request",
					e);
		}
	}

	@Override
	public CertificateRequestDto updateCertificateStatus(Long id, CertificateStatus status) {
		try {
			final CertificateRequest request = certificateRequestRepositoryImpl.findById(id).orElseThrow(
					() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Certificate request not found"));

			request.setStatus(status);
			final CertificateRequest updatedRequest = certificateRequestRepositoryImpl.save(request);
			log.info("Updated certificate request with ID: {} to status: {}", id, status);

			return convertToDTO(updatedRequest);
		} catch (Exception e) {
			log.error("Error occurred while updating certificate status for ID {}: {}", id, e.getMessage(), e);
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Failed to update certificate status",
					e);
		}
	}

	private CertificateRequestDto convertToDTO(CertificateRequest request) {
		return new CertificateRequestDto(request.getId(), request.getName(),
				request.getCustomer() != null ? request.getCustomer().getCid() : null, request.getMobileNumber(),
				request.getFatherName(), request.getCourse().getCode(), request.getCourse().getName(),
				request.getProfile(), request.getRecipt(), request.getStartDate(), request.getEndDate(),
				request.getRequestDate(), request.getBatchTimings(), request.getProjectTitle(), request.getGitUrl(),
				request.getProjectUrl(), request.getStatus());
	}

}
