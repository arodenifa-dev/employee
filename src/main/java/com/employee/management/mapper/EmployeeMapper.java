package com.employee.management.mapper;

import com.employee.management.dto.*;
import com.employee.management.entity.EmployeeDetailEntity;
import com.employee.management.entity.EmployeeEntity;
import com.employee.management.entity.ProjectEntity;
import java.util.List;

public class EmployeeMapper {

  public static EmployeeEntity requestToEntity(EmployeeRequest employeeRequest) {

    EmployeeEntity employeeEntity = new EmployeeEntity();
    List<ProjectRequest> projectRequests = employeeRequest.getProjects();
    EmployeeDetailRequest employeeDetailRequest = employeeRequest.getEmployeeDetail();

    EmployeeDetailEntity employeeDetailEntity = new EmployeeDetailEntity();
    employeeDetailEntity.setId(null);
    employeeDetailEntity.setAddress(employeeDetailRequest.getAddress());
    employeeDetailEntity.setNationality(employeeDetailRequest.getNationality());
    employeeDetailEntity.setVisaRequired(employeeDetailRequest.getVisaRequired());

    List<ProjectEntity> projectEntities =
        projectRequests.stream()
            .map(
                projectRequest -> {
                  ProjectEntity projectEntity = new ProjectEntity();
                  projectEntity.setEmployee(employeeEntity);
                  projectEntity.setName(projectRequest.getName());
                  projectEntity.setTechnology(projectRequest.getTechnology());
                  projectEntity.setArchitectName(projectRequest.getArchitectName());
                  projectEntity.setFunctionalName(projectRequest.getFunctionalName());

                  return projectEntity;
                })
            .toList();

    employeeEntity.setId(null);
    employeeEntity.setName(employeeRequest.getName());
    employeeEntity.setAge(employeeRequest.getAge());
    employeeEntity.setBloodGroup((employeeRequest.getBloodGroup()));
    employeeEntity.setBaseLocation(employeeRequest.getBaseLocation());
    employeeEntity.setSalary(employeeRequest.getSalary());
    employeeEntity.setEmployeeDetail(employeeDetailEntity);
    employeeEntity.setProjects(projectEntities);

    return employeeEntity;
  }

  public static EmployeeResponse entityToResponse(EmployeeEntity employeeEntity) {

    EmployeeDetailEntity newemployeeDetail = employeeEntity.getEmployeeDetail();
    List<ProjectEntity> newprojects = employeeEntity.getProjects();

    EmployeeResponse employeeResponse = new EmployeeResponse();

    EmployeeDetailResponse employeeDetailResponse = new EmployeeDetailResponse();
    employeeDetailResponse.setId(newemployeeDetail.getId());
    employeeDetailResponse.setAddress(newemployeeDetail.getAddress());
    employeeDetailResponse.setNationality(newemployeeDetail.getNationality());
    employeeDetailResponse.setVisaRequired(newemployeeDetail.getVisaRequired());

    List<ProjectResponse> projectResponses =
        newprojects.stream()
            .map(
                project -> {
                  ProjectResponse projectResponse = new ProjectResponse();
                  projectResponse.setId(project.getId());
                  projectResponse.setName(project.getName());
                  projectResponse.setTechnology(project.getTechnology());
                  projectResponse.setArchitectName(project.getArchitectName());
                  projectResponse.setFunctionalName(project.getFunctionalName());

                  return projectResponse;
                })
            .toList();

    employeeResponse.setId(null);
    employeeResponse.setName(employeeEntity.getName());
    employeeResponse.setAge(employeeEntity.getAge());
    employeeResponse.setBloodGroup((employeeEntity.getBloodGroup()));
    employeeResponse.setBaseLocation(employeeEntity.getBaseLocation());
    employeeResponse.setSalary(employeeEntity.getSalary());
    employeeResponse.setEmployeeDetail(employeeDetailResponse);
    employeeResponse.setProjects(projectResponses);

    return employeeResponse;
  }
}
