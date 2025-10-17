package com.service;

import java.util.List;

import com.beans.Employee;

public interface EmployeeService {

	boolean addNewEmployee();

	List<Employee> displayEmp();

	Employee findById(int id);

	List<Employee> findByName( String nm);

	boolean removeById(int id);

	void writeToFile(String fname);

	void readFile(String fname);

}
