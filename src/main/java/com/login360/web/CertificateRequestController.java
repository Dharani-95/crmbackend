package com.login360.web;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.login360.dto.CertificateRequestDto;
import com.login360.model.CertificateRequest.CertificateStatus;
import com.login360.services.CertificateRequestService;
import com.login360.util.FrameResponseUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/services/certificates")
public class CertificateRequestController {

	private final CertificateRequestService service;

	public CertificateRequestController(CertificateRequestService service) {
		this.service = service;
	}

	@PostMapping("/apply")
	public ResponseEntity<Map<String, Object>> applyForCertificate(@RequestBody CertificateRequestDto dto) {
		try {
			log.info("Received certificate request application for student: {}", dto.getName());
			final CertificateRequestDto savedRequest = service.saveCertificateRequest(dto);
			if (savedRequest != null) {
				log.info("Certificate request applied successfully for student: {}", dto.getName());
				return FrameResponseUtil.generateResponse("Applied Successfully", HttpStatus.OK);
			} else {
				log.error("Failed to apply for certificate for student: {}", dto.getName());
				return FrameResponseUtil.generateResponse("Apply failed, please contact admin",
						HttpStatus.INTERNAL_SERVER_ERROR);
			}
		} catch (Exception e) {
			log.error("Error occurred while applying for certificate: {}", e.getMessage(), e);
			return FrameResponseUtil.generateResponse("Unexpected error occurred", HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@PutMapping("/{id}")
	public ResponseEntity<Map<String, Object>> updateCertificateStatus(@PathVariable Long id,
			@RequestParam CertificateStatus status) {
		try {
			log.info("Updating status of certificate request with ID: {} to {}", id, status);
			final CertificateRequestDto updatedRequest = service.updateCertificateStatus(id, status);
			if (updatedRequest != null) {
				return FrameResponseUtil.generateResponse("Status updated successfully", HttpStatus.OK);
			} else {
				return FrameResponseUtil.generateResponse("Failed", HttpStatus.BAD_REQUEST);
			}
		} catch (Exception e) {
			log.error("Error occurred while updating certificate status for ID {}: {}", id, e.getMessage(), e);
			return FrameResponseUtil.generateResponse("Failed to update status", HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/all")
	public ResponseEntity<List<CertificateRequestDto>> getAllCertificateRequests() {
		try {
			log.info("Fetching all certificate requests...");
			final List<CertificateRequestDto> requests = service.getAllRequests();
			if (requests.isEmpty()) {
				log.info("No certificate requests found.");
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(requests);
			}
			log.info("Fetched {} certificate requests.", requests.size());
			return ResponseEntity.ok(requests);
		} catch (Exception e) {
			log.error("Error occurred while fetching all certificate requests: {}", e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}

	@GetMapping("/{id}")
	public ResponseEntity<CertificateRequestDto> getCertificateRequestById(@PathVariable Long id) {
		try {
			log.info("Fetching certificate request with ID: {}", id);
			final CertificateRequestDto request = service.getRequestById(id);
			if (request == null) {
				log.warn("Certificate request not found for ID: {}", id);
				return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
			}
			log.info("Fetched certificate request for ID: {}", id);
			return ResponseEntity.ok(request);
		} catch (Exception e) {
			log.error("Error occurred while fetching certificate request with ID {}: {}", id, e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}

	@GetMapping("/requests/status/{status}")
	public ResponseEntity<List<CertificateRequestDto>> getRequestsByStatus(@PathVariable String status) {
		log.info("Fetching certificate requests with status: {}", status);
		return ResponseEntity.ok(service.getRequestsByStatus(status));
	}

}
