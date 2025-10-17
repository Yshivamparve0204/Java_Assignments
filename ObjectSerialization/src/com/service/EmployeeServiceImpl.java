package com.service;

import java.util.List;
import java.util.Scanner;

import com.beans.Employee;
import com.dao.EmployeeDao;
import com.dao.EmployeeDaoImpl;

public class EmployeeServiceImpl implements EmployeeService{
private EmployeeDao edao;

public EmployeeServiceImpl() {
	super();
	this.edao=new EmployeeDaoImpl();
}

@Override
public boolean addNewEmployee() {
	// TODO Auto-generated method stub
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the id: ");
	int id=sc.nextInt();
	System.out.println("enter the name: ");
	String name=sc.next();
	System.out.println("enter the desgination: ");
	String desg=sc.next();
	System.out.println("enter the salary: ");
	double sal=sc.nextDouble();
	Employee e=new Employee(id,name,desg,sal);
	return edao.save(e);
}

@Override
public List<Employee> displayEmp() {
	
	return edao.displayAll();
}

@Override
public Employee findById(int id) {
	
	return edao.searchById(id);
}

@Override
public List<Employee> findByName(String nm) {
	
	return edao.searchByName(nm);
}

@Override
public boolean removeById(int id) {
	
	return edao.remove(id);
}

@Override
public void writeToFile(String fname) {
	
	edao.writeData(fname);
}

@Override
public void readFile(String fname) {
	
	edao.readData(fname);
}

}
