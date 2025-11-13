package com.fpt.csw.employeemanagement.service;

import com.fpt.csw.employeemanagement.model.Employee;
import com.fpt.csw.employeemanagement.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Service class for Employee business logic
 * Implements the required web service methods
 */
@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    /**
     * Get all employees
     * @return List of all employees
     */
    public List<Employee> getEmployees() {
        return employeeRepository.findAll();
    }

    /**
     * Add a new employee
     * @param employee Employee object to add
     * @return Saved employee
     */
    public Employee addEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    /**
     * Update an existing employee
     * @param employee Employee object with updated data
     * @return Updated employee
     */
    public Employee updateEmployee(Employee employee) {
        Optional<Employee> existingEmployee = employeeRepository.findById(employee.getId());
        if (existingEmployee.isPresent()) {
            Employee emp = existingEmployee.get();
            emp.setName(employee.getName());
            emp.setSalary(employee.getSalary());
            return employeeRepository.save(emp);
        }
        throw new RuntimeException("Employee not found with id: " + employee.getId());
    }

    /**
     * Get employee by ID
     * @param id Employee ID
     * @return Employee object
     */
    public Optional<Employee> getEmployeeById(Long id) {
        return employeeRepository.findById(id);
    }

    /**
     * Delete employee by ID
     * @param id Employee ID
     */
    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }
}
