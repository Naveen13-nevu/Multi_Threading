package com.multithreading.comparators;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;


class Employee{
	
	private String name;
	private int salary;
	
	
	
	public Employee(String name, int salary) {
		this.name = name;
		this.salary = salary;
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	
	@Override
	public String toString() {
		return "Employee [name=" + name + ", salary=" + salary + "]";
	}
	
	
}
public class Sorting {

	public static void main(String [] a) {
		
		Comparator<Employee> com = ( i ,  j) -> {return	i.getSalary() > j.getSalary()?1:-1;};
		
		List<Employee> emp = new ArrayList<>();
		emp.add(new Employee("naveen", 500000) );
		emp.add(new Employee("praveen", 200000) );
		emp.add(new Employee("Arun", 300000) );
		emp.add(new Employee("Guru", 700000) );
		emp.add(new Employee("Ash",100000 ) );
		
		
		Collections.sort(emp,com);
		for(Employee s:emp) {
			System.out.println(s);
		}
		
	}
	
}
