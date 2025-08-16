package com.login360.web;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.login360.dto.DepartmentDto;
import com.login360.model.Department;
import com.login360.services.DepartmentService;
import com.login360.util.FrameResponseUtil;
import com.login360.util.ResponseMessageUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/services/department")
public class DepartmentController {

	private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @PostMapping("/save")
    public ResponseEntity<Map<String, Object>> saveDepartment(@RequestBody DepartmentDto departmentDto) {
        log.debug("saveDepartment {}", departmentDto);
        try {
            final Department department = departmentService.saveOrUpdateDepartment(departmentDto);
            if (department != null) {
                log.info("Successfully saved department: {}", department);
                return FrameResponseUtil.generateResponse(ResponseMessageUtil.SUCCESS, HttpStatus.OK);
            } else {
                log.warn("Failed to save department");
                return FrameResponseUtil.generateResponse("Failed to save department", HttpStatus.BAD_REQUEST);
            }
        } catch (Exception e) {
            log.error("Error while saving department: {}", departmentDto, e);
            return FrameResponseUtil.generateResponse("Error while saving department", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/get/all")
    public ResponseEntity<List<DepartmentDto>> getAllDepartment() {
        log.info("Fetching all departments");
        try {
            final List<DepartmentDto> departments = departmentService.getAllDepartments();
            return new ResponseEntity<>(departments, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Error fetching departments", e);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/get/active")
    public ResponseEntity<List<DepartmentDto>> getActiveDepartment() {
        log.info("Fetching active departments");
        try {
            final List<DepartmentDto> activeDepartments = departmentService.getActiveDepartment();
            return new ResponseEntity<>(activeDepartments, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Error fetching active departments", e);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
