package com.login360.dto;

import java.util.Date;

import com.login360.model.CertificateRequest.CertificateStatus;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CertificateRequestDto {

		private Long id;
	    private String name;
	    private String cid;
	    private String mobileNumber;
	    private String fatherName;
	    private String courseCode;
	    private String courseName;
	    private String profile;
	    private String recipt;
	    private String startDate;
	    private String endDate;
	    private Date requestDate;
	    private String batchTimings;
	    private String projectTitle;
	    private String gitUrl;
	    private String projectUrl;
	    private CertificateStatus status; 

}
