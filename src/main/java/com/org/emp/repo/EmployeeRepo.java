package com.org.emp.repo;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.org.emp.model.Employee;

@Repository
public interface EmployeeRepo extends JpaRepository<Employee, Long> {
	
}