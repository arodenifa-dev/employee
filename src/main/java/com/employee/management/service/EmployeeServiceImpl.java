package com.employee.management.service;

import com.employee.management.dto.*;
import com.employee.management.entity.EmployeeEntity;
import com.employee.management.mapper.EmployeeMapper;
import com.employee.management.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeServiceImpl implements EmployeeService {

  @Autowired private EmployeeRepository employeeRepository;

  /**
   * @param employeeRequest
   * @return
   */
  @Override
  public EmployeeResponse createEmployee(EmployeeRequest employeeRequest) {

    EmployeeEntity employeeEntity = EmployeeMapper.requestToEntity(employeeRequest);

    EmployeeEntity newEmployeeEntity = employeeRepository.save(employeeEntity);

    return EmployeeMapper.entityToResponse(newEmployeeEntity);
  }

  /**
   * @param id
   * @return
   */
  @Override
  public EmployeeResponse getEmployee(Long id) {
    return null;
  }

  /**
   * @param id
   * @param employeeRequest
   * @return
   */
  @Override
  public EmployeeResponse updateEmployee(Long id, EmployeeRequest employeeRequest) {
    return null;
  }

  /**
   * @param id
   */
  @Override
  public void deleteEmployee(Long id) {}
}
