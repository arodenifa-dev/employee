package com.employee.management.dto;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeRequest {

  private Long id;

  private String name;

  private Integer age;

  private String bloodGroup;

  private String baseLocation;

  private Double salary;

  private EmployeeDetailRequest employeeDetail;

  private List<ProjectRequest> projects;
}
