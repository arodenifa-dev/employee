package com.employee.management.service;

import com.employee.management.dto.EmployeeRequest;
import com.employee.management.dto.EmployeeResponse;

public interface EmployeeService {

  public EmployeeResponse createEmployee(EmployeeRequest employeeRequest);

  public EmployeeResponse getEmployee(Long id);

  public EmployeeResponse updateEmployee(Long id, EmployeeRequest employeeRequest);

  public void deleteEmployee(Long id);
}
