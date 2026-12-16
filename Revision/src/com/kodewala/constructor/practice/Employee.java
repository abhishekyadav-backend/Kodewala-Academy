package com.kodewala.constructor.practice;

public class Employee implements Comparable<Employee> {
    
	String name;
	String id;
	public Employee(String name, String id) {
		super();
		this.name = name;
		this.id = id;
	}
	@Override
	public int compareTo(Employee e) {
		int result =  this.name.compareTo(e.name);
		return 0;
	}
	
}
