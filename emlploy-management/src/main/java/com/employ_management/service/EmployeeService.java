package com.employ_management.service;

import java.util.List;

import org.springframework.stereotype.Component;

import com.employ_management.model.Employee;

@Component
public interface EmployeeService {

	Employee saveEmployee(Employee employee);

	List<Employee> getAllEmployees();

	Employee getEmployeeById(Long id);

	Employee updateEmployee(Long id, Employee employee);

	void deleteEmployee(Long id);

}
