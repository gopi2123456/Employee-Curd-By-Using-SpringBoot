package com.codegnan.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.codegnan.model.Employee;
@Service
public interface EmployeeService {
	List<Employee> getAllEmployees();

	Employee getEmployeeById(long id);

	Employee saveEmployee(Employee employee);

	void deleteEmployee(Long id);

}
