package com.fpt.csw.employeemanagement.repository;

import com.fpt.csw.employeemanagement.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for Employee entity
 * Provides CRUD operations through Spring Data JPA
 */
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
