package com.dao;

import java.util.List;

import com.beans.Employee;

public interface EmployeeDao {

	boolean save(Employee e);

	List<Employee> displayAll();

	Employee searchById(int id);

	List<Employee> searchByName( String nm);

	boolean remove(int id);

	void writeData(String fname);

	void readData(String fname);

}
