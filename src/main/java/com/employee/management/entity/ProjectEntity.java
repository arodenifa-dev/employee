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
@Table(name = "project")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProjectEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  @Column(name = "id", nullable = false)
  private Long id;

  @Column(name = "name", nullable = false, length = 50, unique = true)
  private String name;

  @Column(name = "technology", nullable = false, length = 100)
  private String technology;

  @Column(name = "architect_name", nullable = false, length = 100)
  private String architectName;

  @Column(name = "functional_name", nullable = false, length = 100)
  private String functionalName;

  @ManyToOne
  @JoinColumn(name = "employee_id")
  private EmployeeEntity employee;

  @CreationTimestamp
  @Column(name = "created_date", nullable = false, updatable = false)
  private LocalDateTime createdDate;

  @UpdateTimestamp
  @Column(name = "updated_date")
  private LocalDateTime updatedDate;
}
