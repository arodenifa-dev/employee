package com.employee.management.controller;

import com.employee.management.dto.EmployeeRequest;
import com.employee.management.dto.EmployeeResponse;
import com.employee.management.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {

  @Autowired private EmployeeService employeeService;

  @PostMapping("employee")
  public ResponseEntity<EmployeeResponse> createEmployee(@RequestBody EmployeeRequest request) {

    return ResponseEntity.ok(employeeService.createEmployee(request));
  }
}
