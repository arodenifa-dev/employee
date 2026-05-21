package com.employee.management.repository;

import com.employee.management.entity.EmployeeDetailEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeDetailRepository extends JpaRepository<EmployeeDetailEntity, Long> {}
