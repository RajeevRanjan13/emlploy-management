package com.employ_management.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.employ_management.model.Employee;
import com.employ_management.repository.EmployeeRepository;
import com.employ_management.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService{

	private final EmployeeRepository employeeRepository;

	public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
		this.employeeRepository = employeeRepository;
	}

	// ✅ CREATE
	@Override
	public Employee saveEmployee(Employee employee) {
		return employeeRepository.save(employee);
	}

	// ✅ READ (ALL)
	@Override
	public List<Employee> getAllEmployees() {
		return employeeRepository.findAll();
	}

	// ✅ READ (BY ID)
	@Override
	public Employee getEmployeeById(Long id) {
		return employeeRepository.findById(id).orElse(null);
	}

	// ✅ UPDATE
	@Override
	public Employee updateEmployee(Long id, Employee employee) {
		Employee existingEmployee = employeeRepository.findById(id).orElse(null);

		if (existingEmployee != null) {
			existingEmployee.setFirstName(employee.getFirstName());
			existingEmployee.setLastName(employee.getLastName());
			existingEmployee.setEmail(employee.getEmail());
			return employeeRepository.save(existingEmployee);
		}
		return null;
	}

	// ✅ DELETE
	@Override
	public void deleteEmployee(Long id) {
		employeeRepository.deleteById(id);
	}

}
