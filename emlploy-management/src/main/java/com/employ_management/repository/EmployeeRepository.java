package com.employ_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.employ_management.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long>{

}
