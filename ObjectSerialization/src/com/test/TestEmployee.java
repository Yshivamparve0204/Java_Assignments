package com.test;

import java.util.List;
import java.util.Scanner;

import com.beans.Employee;
import com.service.EmployeeService;
import com.service.EmployeeServiceImpl;

public class TestEmployee {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc=new Scanner(System.in);
EmployeeService es=new EmployeeServiceImpl();
es.readFile("empdata.txt");
int choice=0;
do {
	System.out.println("1.add new employee \n 2.display all\n 3.find employee by id");
	System.out.println("4.find by name\n 5.remove by id\n 6.remove by name\n choice");
	choice=sc.nextInt();
	switch(choice)
	{
	case 1->{
		boolean status=es.addNewEmployee();
		if(status)
		{
			System.out.println("added successfully");
		}
		else {
			System.out.println("not added");
		}
	}
	case 2->
	{
		List<Employee>li=es.displayEmp();
		li.forEach(System.out::println);
		
	}
	case 3->
	{
		System.out.println("enter the id:");
		int id=sc.nextInt();
		Employee e=es.findById(id);
		System.out.println(e);
		}
	case 4->{
		System.out.println("enter the name:");
		String nm=sc.next();
		List<Employee>lst=es.findByName(nm);
			lst.forEach(System.out::println);	
	}
	case 5->
	{
		System.out.println("enter the id:");
		int id=sc.nextInt();
		boolean status=es.removeById(id);
		if(status)
		{
			System.out.println("deleted successfully");
		}
		else {
			System.out.println("not found");
		}
	}
	case  6->
	{es.writeToFile("empdata.txt");
	sc.close();
	System.out.println("thank you for visiting");
		
	}
	}
}while(choice!=10);

	}

}
