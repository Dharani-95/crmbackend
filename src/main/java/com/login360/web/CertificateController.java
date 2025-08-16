package com.login360.web;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Base64;
import java.util.Date;
import java.util.List;

import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.xhtmlrenderer.pdf.ITextRenderer;

import com.login360.dao.StudentOnboardRepositoryImpl;
import com.login360.exception.CustomRuntimeException;
import com.login360.model.Customers;
import com.login360.model.StudentOnboard;
import com.login360.services.CustomerService;
import com.login360.util.DateUtil;
import com.login360.util.PdfToImageConverter;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@RequestMapping("/services")
public class CertificateController {

	private final SpringTemplateEngine templateEngine;

	private final CustomerService customerService;

	private final StudentOnboardRepositoryImpl studentOnboardRepositoryImpl;

	private final PdfToImageConverter converter;

	public CertificateController(SpringTemplateEngine templateEngine, CustomerService customerService,
			StudentOnboardRepositoryImpl studentOnboardRepositoryImpl, PdfToImageConverter converter) {
		this.templateEngine = templateEngine;
		this.customerService = customerService;
		this.studentOnboardRepositoryImpl = studentOnboardRepositoryImpl;
		this.converter = converter;
	}

	@GetMapping("/pdf/cert/download/{cid}")
	public ResponseEntity<?> downloadPdf(@PathVariable String cid) {
		try {
			log.debug("downloadPdf cid: {}", cid);
			final ByteArrayInputStream pdfStream = generatePdf(cid);
			final Customers customer = customerService.getCustomer(cid);
			final HttpHeaders headers = new HttpHeaders();
			headers.add("Content-Type", "application/pdf");
			headers.add("Content-Disposition", "attachment; filename=" + formatFileName(customer) + "_certificate.pdf");
			return new ResponseEntity<>(new InputStreamResource(pdfStream), headers, HttpStatus.OK);
		} catch (Exception e) {
			log.error("Error generating PDF for customer {}: {}", cid, e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to generate PDF certificate");
		}
	}

	@GetMapping("/img/cert/download/{cid}")
	public ResponseEntity<?> downloadImage(@PathVariable String cid) {
		try {
			log.debug("downloadImage cid: {}", cid);
			final ByteArrayInputStream pdfStream = generatePdf(cid);
			final ByteArrayOutputStream imageStream = converter.convertPdfToImage(pdfStream);
			final byte[] imageBytes = imageStream.toByteArray();
			final Customers customer = customerService.getCustomer(cid);
			final HttpHeaders headers = new HttpHeaders();
			headers.add("Content-Disposition", "attachment; filename=" + formatFileName(customer) + "_certificate.png");
			headers.add("Content-Type", "image/png");
			return new ResponseEntity<>(imageBytes, headers, HttpStatus.OK);
		} catch (Exception e) {
			log.error("Error generating image for customer {}: {}", cid, e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to generate image certificate");
		}
	}

	private ByteArrayInputStream generatePdf(String cid) throws Exception {
		final Context context = new Context();
		final Customers customer = customerService.getCustomer(cid);
		context.setVariable("customer", customer);
		context.setVariable("customerProfile", customer.getProfile());
		context.setVariable("courseName", customer.getCourse().getName());
		context.setVariable("courseProfile", customer.getCourse().getProfile());
		context.setVariable("courseCode", customer.getCourse().getCode());
		final List<StudentOnboard> listOnboard = studentOnboardRepositoryImpl.findBycustomer(customer);
		context.setVariable("billNo", !listOnboard.isEmpty() ? listOnboard.get(0).getBillNumber()
				: customer.getMobileNumber().substring(customer.getMobileNumber().length() - 4));
		context.setVariable("certId", generateCertId(customer, listOnboard));
		context.setVariable("currentDate", DateUtil.currentDate());
		context.setVariable("completeDate", customer.getJoinDate() + " to " + customer.getCompleteDate());
		String base64Image = getImageAsBase64("/static/image/MamSign.png"); // path relative to classpath root
		context.setVariable("signImage", base64Image);
		String bgBase64 = getImageAsBase64("/static/image/cert-certificate.png");
		System.out.println("Base64 starts with: " + bgBase64.substring(0, 30));
		String style = String.format(
				"background-image: url('%s'); width: 100%%; height: 100vh; padding: 50px; background-size: cover; background-repeat: no-repeat; overflow: hidden; font-family: fantasy;",
				bgBase64);
		context.setVariable("bodyStyle", style);

		final String courseCode = customer.getCourse().getCode();
		String htmlContent = null;
		if (courseCode.contains("ALJAVA") || courseCode.contains("ALPYTHON")) {
			htmlContent = templateEngine.process("certif_ai", context);
		} else {
			htmlContent = templateEngine.process("certif", context);
		}
		try {
			return convertHtmlToPdf(htmlContent);
		} catch (IOException e) {
			log.error("Error generating PDF for customer {}: {}", cid, e.getMessage(), e);
			throw new CustomRuntimeException("Error generating PDF");
		}
	}

	private ByteArrayInputStream convertHtmlToPdf(String htmlContent) throws IOException {
		try (ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
			final ITextRenderer renderer = new ITextRenderer();
			renderer.setDocumentFromString(htmlContent);
			renderer.layout();
			renderer.createPDF(outputStream);
			return new ByteArrayInputStream(outputStream.toByteArray());
		} catch (Exception e) {
			log.error("Error generating PDF from HTML content: {}", e.getMessage(), e);
			throw new IOException("Error generating PDF", e);
		}
	}

	private String formatFileName(Customers customer) {
		final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss");
		final String dateString = dateFormat.format(new Date());
		return customer.getName() + "_" + dateString;
	}

	private String generateCertId(Customers customer, List<StudentOnboard> listOnboard) {
		return "LTE" + DateUtil.currentYear() + customer.getCourse().getCode()
				+ (!listOnboard.isEmpty() ? listOnboard.get(0).getBillNumber()
						: customer.getMobileNumber().substring(customer.getMobileNumber().length() - 4))
				+ customer.getId();
	}

	public String getImageAsBase64(String pathInClasspath) {
		try (InputStream is = getClass().getResourceAsStream(pathInClasspath)) {
			if (is == null) {
				throw new RuntimeException("Image not found: " + pathInClasspath);
			}
			byte[] bytes = is.readAllBytes();
			String base64 = Base64.getEncoder().encodeToString(bytes);
			return "data:image/png;base64," + base64;
		} catch (Exception e) {
			throw new RuntimeException("Failed to load image", e);
		}
	}

}
