package com.dao;

import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.beans.Employee;

public class EmployeeDaoImpl implements EmployeeDao {
	static List<Employee>lst;
	static {
lst=new ArrayList<>();
	}
	@Override
	public boolean save(Employee e) {
		// TODO Auto-generated method stub
		return lst.add(e);
	}
	@Override
	public List<Employee> displayAll() {
		// TODO Auto-generated method stub
		return lst;
	}
	@Override
	public Employee searchById(int id) {
		int pos=lst.indexOf(new Employee(id));
		if(pos!=-1)
		{
			return lst.get(pos);
		}
		return null;
	}
	@Override
	public List<Employee> searchByName( String nm) {
		// TODO Auto-generated method stub
		List<Employee>em=lst.stream().filter(e->e.getEname().equals(nm)).collect(Collectors.toList());
		if(em.size()>0)
		{
			return em;
		}
				
		return null;
	}
	@Override
	public boolean remove(int id) {
		// TODO Auto-generated method stub
		return lst.remove(new Employee(id));
	}
	@Override
	public void writeData(String fname) {
		try(ObjectOutputStream obj=new ObjectOutputStream(new FileOutputStream(fname)))
		{
			for(Employee e:lst)
			obj.writeObject(e);
		} catch(FileNotFoundException e)
		{
			e.printStackTrace();
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}
		
	}
	@Override
	public void readData(String fname) {
		File f=new File(fname);
		if(f.exists())
		{
			try(ObjectInputStream ois=new ObjectInputStream(new FileInputStream("empdata.txt")))
			{
				while(true)
				{
					Employee e=(Employee)ois.readObject();
					lst.add(e);
				}
			}
			catch(EOFException e)
			{
				e.printStackTrace();
			}
			catch(FileNotFoundException e)
			{
				e.printStackTrace();
			}
			catch(ClassNotFoundException e)
			{
				e.printStackTrace();
			}
			catch(IOException e)
			{
				e.printStackTrace();
				
			}
		}
		System.out.println("size"+lst.size());
		
	}

}
