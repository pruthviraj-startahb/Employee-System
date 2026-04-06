package com.org.emp.service;

import java.util.List;

import com.org.emp.model.Employee;

public interface EmployeeService {

	List<Employee> getAllEmployees();

	void saveEmployee(Employee employee);

	Employee getEmployeeById(Long id);

	void deleteEmployeeById(Long id);
	
	void deleteAllEmployees();
}
