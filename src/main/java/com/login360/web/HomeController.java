package com.login360.web;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
public class HomeController {

	 @GetMapping("/services")
	    public ResponseEntity<String> getRoot() {
	        log.info("Root endpoint called");
	        return ResponseEntity.ok("Application Running");
	    }

}
