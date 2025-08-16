package com.login360.dto;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class FollowupDto {
    
    private long id;
    
    private String fcontent;
    
    private String cid;
    
    private String assigneeName;
    
    private String customerName;
    
    private String fDate;
    
    private LocalDateTime formatedDate;
    
    private String uid;
    
    private String profile;
    
    private String color;
    
    private String followupBy;

 
}