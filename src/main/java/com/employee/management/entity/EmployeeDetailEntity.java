package com.employee.management.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Table(name = "employee-detail")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDetailEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  @Column(name = "id", nullable = false, unique = true)
  private Long id;

  @Column(name = "address", nullable = false, length = 50)
  private String address;

  @Column(name = "nationality", nullable = false, length = 50)
  private String nationality;

  @Column(name = "visa_required", nullable = false)
  private Boolean visaRequired;

  @CreationTimestamp
  @Column(name = "created_date", nullable = false, updatable = false)
  private LocalDateTime createdDate;

  @UpdateTimestamp
  @Column(name = "updated_date")
  private LocalDateTime updatedDate;
}
